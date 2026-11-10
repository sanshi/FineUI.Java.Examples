package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.UploadedFile;
import com.fineui.java.core.controls.FileUpload;
import com.fineui.java.core.controls.Label;
import com.fineui.java.examples.code.UploadPageBase;

import java.util.ArrayList;
import java.util.List;

@FineUIPage("form/file-upload-drag-drop-auto")
public class FileUploadDragDropAuto extends UploadPageBase {

    protected FileUpload filePhotos;
    protected Label labResult;

    public void filePhotos_FileSelected(Object sender, EventArgs e) {
        List<String> names = new ArrayList<>();
        // 先校验整批。例如第二张图片超过 2 MB 时保留两张图片，让用户重新选择。
        for (UploadedFile file : filePhotos.getPostedFiles()) {
            String error = validateUploadFile(file);
            if (error != null) {
                filePhotos.markInvalid(file.fileName() + "（" + error + "）");
                return;
            }
            names.add(file.fileName());
        }

        labResult.setText("服务器收到：" + String.join("、", names));
        filePhotos.reset();
    }
}
