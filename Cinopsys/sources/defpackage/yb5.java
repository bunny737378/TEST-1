package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class yb5 extends bki {
    public static void i0(File file, File file2) {
        if (!file.exists()) {
            throw new wa5(file);
        }
        if (file2.exists() && !file2.delete()) {
            throw new wa5(file, file2, "Tried to overwrite the destination, but failed to delete it.");
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new nb5(dq4.f(file, file2, "Failed to create target directory."));
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                tl8.j(fileInputStream, fileOutputStream);
                fileOutputStream.close();
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    nal.g(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                nal.g(fileInputStream, th3);
                throw th4;
            }
        }
    }

    public static void j0(File file) {
        Iterator it = new ub5(file).iterator();
        while (true) {
            boolean z = true;
            while (true) {
                a2 a2Var = (a2) it;
                if (!a2Var.hasNext()) {
                    return;
                }
                File file2 = (File) a2Var.next();
                if (file2.delete() || !file2.exists()) {
                    if (!z) {
                    }
                }
                z = false;
            }
        }
    }

    public static byte[] k0(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyOf, i3, i2);
                if (i4 < 0) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                    fileInputStream.close();
                    return bArrCopyOf;
                }
                i2 -= i4;
                i3 += i4;
            }
            int i5 = fileInputStream.read();
            if (i5 != -1) {
                b25 b25Var = new b25();
                b25Var.write(i5);
                tl8.j(fileInputStream, b25Var);
                int size = b25Var.size() + i;
                if (size < 0) {
                    throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                }
                byte[] bArrC = b25Var.c();
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                ze0.x0(i, 0, b25Var.size(), bArrC, bArrCopyOf);
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(fileInputStream, th);
                throw th2;
            }
        }
    }
}
