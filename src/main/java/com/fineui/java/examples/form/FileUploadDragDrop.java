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
    protected Label labPhotoResult;
    protected Label labPhotosResult;

    public void btnSubmit_Click(Object sender, EventArgs e) {
        labPhotoResult.setText("单张图片：" + formatUploadedFiles(filePhoto.getPostedFiles()));
        labPhotosResult.setText("多张图片：" + formatUploadedFiles(filePhotos.getPostedFiles()));
        SimpleForm1.reset();
    }

    private String formatUploadedFiles(List<UploadedFile> files) {
        List<String> results = new ArrayList<>();
        for (UploadedFile file : files) {
            String error = validateUploadFile(file);
            results.add(error == null ? file.fileName() : file.fileName() + "（" + error + "）");
        }

        return results.isEmpty() ? "未选择文件" : String.join("、", results);
    }
}
