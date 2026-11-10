package com.fineui.java.examples.form;

import com.fineui.java.core.EventArgs;
import com.fineui.java.core.FineUIPage;
import com.fineui.java.core.UploadedFile;
import com.fineui.java.core.controls.FileUpload;
import com.fineui.java.core.controls.Label;
import com.fineui.java.core.controls.SimpleForm;
import com.fineui.java.examples.code.UploadPageBase;

import java.util.ArrayList;
import java.util.List;

@FineUIPage("form/file-upload-drag-drop")
public class FileUploadDragDrop extends UploadPageBase {

    protected SimpleForm SimpleForm1;
    protected FileUpload filePhoto;
    protected FileUpload filePhotos;
    protected Label labResult;

    public void btnSubmit_Click(Object sender, EventArgs e) {
        List<UploadedFile> files = new ArrayList<>(filePhoto.getPostedFiles());
        files.addAll(filePhotos.getPostedFiles());

        List<String> results = new ArrayList<>();
        for (UploadedFile file : files) {
            String error = validateUploadFile(file);
            results.add(error == null ? file.fileName() : file.fileName() + "（" + error + "）");
        }

        labResult.setText(results.isEmpty() ? "请选择图片。" : "服务器收到：" + String.join("、", results));
        SimpleForm1.reset();
    }
}
