package main

import (
	"fmt"
	"strconv"
	"strings"
)

type TreeNode struct {
	Val   int
	Left  *TreeNode
	Right *TreeNode
}

type Codec struct {
}

func Constructor() (_ Codec) {
	return
}

// Serializes a tree to a single string.
func (this *Codec) serialize(root *TreeNode) string {
	var ans []string
	var preOrder func(*TreeNode)
	preOrder = func(node *TreeNode) {
		if node != nil {
			ans = append(ans, strconv.Itoa(node.Val))
			preOrder(node.Left)
			preOrder(node.Right)
		}
	}
	preOrder(root)
	return strings.Join(ans, ",")
}

// Deserializes your encoded data to tree.
func (this *Codec) deserialize(data string) *TreeNode {
	if data == "" {
		return nil
	}
	vals := strings.Split(data, ",")
	var dfs func(left, right int) *TreeNode
	dfs = func(left, right int) *TreeNode {
		if len(vals) == 0 {
			return nil
		}
		val, _ := strconv.Atoi(vals[0])
		if val < left || val > right {
			return nil
		}
		// 利用条件二叉搜索树
		vals = vals[1:]
		node := &TreeNode{val, nil, nil}
		node.Left = dfs(left, val)
		node.Right = dfs(val, right)
		return node
	}
	return dfs(-1, 10007)
}

func main() {
	var ans []string
	fmt.Println(len(ans))
	fmt.Println(cap(ans))
}
