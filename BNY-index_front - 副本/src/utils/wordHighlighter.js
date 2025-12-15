/**
 * 构建 AC 自动机节点
 */
function createNode() {
  return { children: new Map(), fail: null, outputs: [] }
}

/**
 * 根据词库构建自动机
 * @param {Array<{id:number|string, word:string}>} words
 */
export function buildAutomaton(words = []) {
  const root = createNode()

  words.forEach(({ id, word }) => {
    if (!word) return
    let node = root
    for (const ch of Array.from(word)) {
      if (!node.children.has(ch)) node.children.set(ch, createNode())
      node = node.children.get(ch)
    }
    node.outputs.push({ id, word })
  })

  const queue = []
  for (const child of root.children.values()) {
    child.fail = root
    queue.push(child)
  }

  while (queue.length) {
    const current = queue.shift()
    for (const [ch, child] of current.children) {
      let f = current.fail
      while (f && !f.children.has(ch)) f = f.fail
      child.fail = f ? f.children.get(ch) : root
      child.outputs = child.outputs.concat(child.fail.outputs)
      queue.push(child)
    }
  }

  return root
}

/**
 * 在文本中查找所有匹配的词（可能重叠）
 * @param {Object} root - 自动机根节点
 * @param {string} text
 * @returns {Array<{start:number,end:number,id:number|string,word:string}>}
 */
export function findMatches(root, text = '') {
  if (!root || !text) return []

  const chars = Array.from(text)
  const matches = []
  let node = root

  for (let i = 0; i < chars.length; i++) {
    const ch = chars[i]
    while (node && !node.children.has(ch)) node = node.fail
    if (!node) {
      node = root
      continue
    }
    node = node.children.get(ch)
    if (node.outputs.length) {
      node.outputs.forEach((out) => {
        matches.push({
          start: i - Array.from(out.word).length + 1,
          end: i,
          id: out.id,
          word: out.word
        })
      })
    }
  }

  return matches
}

/**
 * 选择最长优先且不重叠的匹配
 * @param {Array<{start:number,end:number,id:number|string,word:string}>} matches
 */
export function pickLongestNonOverlapping(matches = []) {
  const sorted = matches
    .slice()
    .sort((a, b) => (b.end - b.start) - (a.end - a.start) || a.start - b.start)
  const taken = []
  const occupied = new Set()

  for (const m of sorted) {
    let conflict = false
    for (let i = m.start; i <= m.end; i++) {
      if (occupied.has(i)) {
        conflict = true
        break
      }
    }
    if (!conflict) {
      taken.push(m)
      for (let i = m.start; i <= m.end; i++) occupied.add(i)
    }
  }

  return taken.sort((a, b) => a.start - b.start)
}
