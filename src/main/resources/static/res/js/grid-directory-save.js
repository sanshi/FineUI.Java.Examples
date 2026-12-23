/*
 * 三个树表格行拖拽示例共用的保存操作。页面绑定文件类型，保存按钮遍历整棵树，
 * Java 后台校验目录后写入本页会话，再调用 showDirectorySaveResult 显示保存结果。
 */

/**
 * 数据一次性加载完成，空目录仍可接收文件。例如将 css 的最后一个文件移走后，刷新仍保留文件夹。
 * @example
 * markDirectoryRow(row);
 */
function markDirectoryRow(row) {
    if (row.values.Type === '文件夹') {
        row.leaf = false;
        row.children = row.children || [];
    }
}

/**
 * 保存所有目录和文件的同级顺序、父目录，连同折叠分支里的子项一起提交。
 * @example
 * <f:button click-handler="onSaveDirectoryClick"></f:button>
 */
function onSaveDirectoryClick(event) {
    const rows = [];
    F.ui.Grid1.forEachRow(function (row, path, index, siblings, parent) {
        rows.push({ id: String(row.id), parentId: parent ? String(parent.id) : null });
    });
    F.doPostBack({
        eventName: 'SaveDirectory',
        eventArgument: { rows: rows },
        error: function () {
            showDirectorySaveResult(false);
            return false;
        }
    });
}

/**
 * 重新请求本页，由服务器读取上次保存的目录。未保存的拖动会随页面刷新放弃。
 * @example
 * <f:button click-handler="onRefreshDirectoryClick"></f:button>
 */
function onRefreshDirectoryClick(event) {
    window.location.reload();
}

/**
 * 显示这次保存的实际结果。只有服务器完成校验并写入会话后才显示成功。
 * @example
 * showDirectorySaveResult(true);
 */
function showDirectorySaveResult(saved) {
    document.getElementById('rowSortResult').textContent = saved
        ? '目录已保存，刷新后可查看。'
        : '保存失败，原有目录仍然保留。';
}
