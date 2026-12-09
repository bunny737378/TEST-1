package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
public final class x1a implements r57 {
    public static final bg2 j = new bg2((byte) 19);
    public final yb3 a;
    public final File b;
    public final v32 c;
    public final String d;
    public final String e;
    public final String f;
    public final v4a g;
    public final cvg h;
    public final cvg i;

    public x1a(yb3 yb3Var, File file) {
        yb3Var.getClass();
        this.a = yb3Var;
        this.b = file;
        Object obj = i2a.b;
        this.c = new v32(new ij0(file, null, (byte) 5), ip4.q, -2, hp1.q);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new v4a();
        final byte b = 0;
        this.h = new cvg(new et5(this) { // from class: t1a
            public final /* synthetic */ x1a t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws Throwable {
                Throwable th;
                ParcelFileDescriptor parcelFileDescriptorOpen;
                byte b2 = b;
                x1a x1aVar = this.t;
                switch (b2) {
                    case 0:
                        File file2 = new File(bjb.D(x1aVar.b.getAbsolutePath(), x1aVar.d));
                        x1a.f(file2);
                        return file2;
                    default:
                        koe.a.getClass();
                        File file3 = new File(bjb.D(x1aVar.b.getAbsolutePath(), x1aVar.e));
                        x1a.f(file3);
                        joe joeVar = null;
                        try {
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                parcelFileDescriptorOpen.getClass();
                                NativeSharedCounter nativeSharedCounter = ioe.b;
                                if (nativeSharedCounter != null) {
                                    int fd = parcelFileDescriptorOpen.getFd();
                                    if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                                        long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                                        if (jNativeCreateSharedCounter >= 0) {
                                            joeVar = new joe(nativeSharedCounter, jNativeCreateSharedCounter);
                                        } else {
                                            w46.k("Failed to mmap counter file");
                                        }
                                    } else {
                                        w46.k("Failed to truncate counter file");
                                    }
                                } else {
                                    ds.r("DataStore failed to load the native library to create SharedCounter.");
                                }
                                parcelFileDescriptorOpen.close();
                                return joeVar;
                            } catch (Throwable th2) {
                                th = th2;
                                if (parcelFileDescriptorOpen != null) {
                                    parcelFileDescriptorOpen.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            parcelFileDescriptorOpen = null;
                        }
                        break;
                }
            }
        });
        final byte b2 = 1;
        this.i = new cvg(new et5(this) { // from class: t1a
            public final /* synthetic */ x1a t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws Throwable {
                Throwable th;
                ParcelFileDescriptor parcelFileDescriptorOpen;
                byte b3 = b2;
                x1a x1aVar = this.t;
                switch (b3) {
                    case 0:
                        File file2 = new File(bjb.D(x1aVar.b.getAbsolutePath(), x1aVar.d));
                        x1a.f(file2);
                        return file2;
                    default:
                        koe.a.getClass();
                        File file3 = new File(bjb.D(x1aVar.b.getAbsolutePath(), x1aVar.e));
                        x1a.f(file3);
                        joe joeVar = null;
                        try {
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                parcelFileDescriptorOpen.getClass();
                                NativeSharedCounter nativeSharedCounter = ioe.b;
                                if (nativeSharedCounter != null) {
                                    int fd = parcelFileDescriptorOpen.getFd();
                                    if (nativeSharedCounter.nativeTruncateFile(fd) == 0) {
                                        long jNativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                                        if (jNativeCreateSharedCounter >= 0) {
                                            joeVar = new joe(nativeSharedCounter, jNativeCreateSharedCounter);
                                        } else {
                                            w46.k("Failed to mmap counter file");
                                        }
                                    } else {
                                        w46.k("Failed to truncate counter file");
                                    }
                                } else {
                                    ds.r("DataStore failed to load the native library to create SharedCounter.");
                                }
                                parcelFileDescriptorOpen.close();
                                return joeVar;
                            } catch (Throwable th2) {
                                th = th2;
                                if (parcelFileDescriptorOpen != null) {
                                    parcelFileDescriptorOpen.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            parcelFileDescriptorOpen = null;
                        }
                        break;
                }
            }
        });
    }

    public static void f(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                vbd.t("Unable to create parent directories of ", file);
                return;
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[Catch: all -> 0x00cc, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00cc, blocks: (B:36:0x00a9, B:51:0x00c8, B:52:0x00cb), top: B:73:0x0022, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8 A[Catch: all -> 0x00cc, TRY_ENTER, TryCatch #6 {all -> 0x00cc, blocks: (B:36:0x00a9, B:51:0x00c8, B:52:0x00cb), top: B:73:0x0022, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [t4a] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v0, types: [gt5, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [gt5] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [v4a] */
    /* JADX WARN: Type inference failed for: r8v19, types: [v4a] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [t4a] */
    /* JADX WARN: Type inference failed for: r9v8, types: [v4a] */
    @Override // defpackage.r57
    public final Object a(ja3 ja3Var, gt5 gt5Var) throws Throwable {
        v1a v1aVar;
        ?? r10;
        FileOutputStream fileOutputStream;
        Throwable th;
        ?? r9;
        ?? r8;
        ?? r1;
        FileOutputStream fileOutputStream2;
        FileLock fileLock;
        FileLock fileLock2;
        Object objJ;
        ?? r0;
        ?? r11;
        if (ja3Var instanceof v1a) {
            v1aVar = (v1a) ja3Var;
            int i = v1aVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                v1aVar.B = i - Integer.MIN_VALUE;
            } else {
                v1aVar = new v1a(this, ja3Var);
            }
        } else {
            v1aVar = new v1a(this, ja3Var);
        }
        ?? r12 = v1aVar.z;
        int i2 = v1aVar.B;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    if (i2 == 0) {
                        d26.N(r12);
                        v1aVar.v = (ojg) gt5Var;
                        v4a v4aVar = this.g;
                        v1aVar.w = v4aVar;
                        v1aVar.B = 1;
                        Object objC = v4aVar.c(v1aVar);
                        r12 = v4aVar;
                        r10 = gt5Var;
                        if (objC != jc3Var) {
                        }
                        return jc3Var;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            fileLock = v1aVar.y;
                            fileOutputStream2 = v1aVar.x;
                            v4a v4aVar2 = v1aVar.w;
                            try {
                                d26.N(r12);
                                r0 = v4aVar2;
                                r11 = r12;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                try {
                                    nal.g(fileOutputStream2, null);
                                    r0.g(null);
                                    return r11;
                                } catch (Throwable th2) {
                                    th = th2;
                                    r12 = r0;
                                    r12.g(null);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        }
                        fileOutputStream2 = v1aVar.x;
                        r8 = v1aVar.w;
                        gt5 gt5Var2 = (gt5) v1aVar.v;
                        try {
                            d26.N(r12);
                            r1 = gt5Var2;
                            r8 = r8;
                            r9 = r12;
                            fileLock2 = (FileLock) r9;
                            try {
                                v1aVar.v = null;
                                v1aVar.w = r8;
                                v1aVar.x = fileOutputStream2;
                                v1aVar.y = fileLock2;
                                v1aVar.B = 3;
                                objJ = r1.j(v1aVar);
                                if (objJ != jc3Var) {
                                    r0 = r8;
                                    fileLock = fileLock2;
                                    r11 = objJ;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    nal.g(fileOutputStream2, null);
                                    r0.g(null);
                                    return r11;
                                }
                                return jc3Var;
                            } catch (Throwable th4) {
                                fileLock = fileLock2;
                                th = th4;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            fileLock = null;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    }
                    v4a v4aVar3 = v1aVar.w;
                    gt5 gt5Var3 = (gt5) v1aVar.v;
                    d26.N(r12);
                    r12 = v4aVar3;
                    r10 = gt5Var3;
                    bg2 bg2Var = j;
                    v1aVar.v = (ojg) r10;
                    v1aVar.w = r12;
                    v1aVar.x = fileOutputStream;
                    v1aVar.B = 2;
                    Object objP = bg2Var.p(fileOutputStream, v1aVar);
                    if (objP != jc3Var) {
                        ?? r7 = r12;
                        r9 = objP;
                        r8 = r7;
                        r1 = r10;
                        fileOutputStream2 = fileOutputStream;
                        fileLock2 = (FileLock) r9;
                        v1aVar.v = null;
                        v1aVar.w = r8;
                        v1aVar.x = fileOutputStream2;
                        v1aVar.y = fileLock2;
                        v1aVar.B = 3;
                        objJ = r1.j(v1aVar);
                        if (objJ != jc3Var) {
                            r0 = r8;
                            fileLock = fileLock2;
                            r11 = objJ;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            nal.g(fileOutputStream2, null);
                            r0.g(null);
                            return r11;
                        }
                    }
                    return jc3Var;
                } catch (Throwable th6) {
                    th = th6;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
                fileOutputStream = new FileOutputStream((File) this.h.getValue());
            } catch (Throwable th7) {
                th = th7;
                r12.g(null);
                throw th;
            }
        } catch (Throwable th8) {
            r12 = v1aVar;
            try {
                throw th8;
            } catch (Throwable th9) {
                nal.g(gt5Var, th8);
                throw th9;
            }
        }
    }

    @Override // defpackage.r57
    public final Object b(ja3 ja3Var) {
        cvg cvgVar = this.i;
        if (cvgVar.a()) {
            joe joeVar = (joe) ((koe) cvgVar.getValue());
            return new Integer(joeVar.b.nativeGetCounterValue(joeVar.c));
        }
        return i53.T(this.a, new vb2(this, null, (byte) 5), ja3Var);
    }

    @Override // defpackage.r57
    public final Object c(kp3 kp3Var) {
        cvg cvgVar = this.i;
        if (cvgVar.a()) {
            joe joeVar = (joe) ((koe) cvgVar.getValue());
            return new Integer(joeVar.b.nativeIncrementAndGetCounterValue(joeVar.c));
        }
        return i53.T(this.a, new tf1(this, null, (byte) 13), kp3Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc A[Catch: all -> 0x00ec, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x00ec, blocks: (B:53:0x00cc, B:67:0x00e8, B:68:0x00eb), top: B:100:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8 A[Catch: all -> 0x00ec, TRY_ENTER, TryCatch #9 {all -> 0x00ec, blocks: (B:53:0x00cc, B:67:0x00e8, B:68:0x00eb), top: B:100:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r20v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r2v10, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v13, types: [v4a] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, w1a] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [t4a] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, java.io.Closeable] */
    @Override // defpackage.r57
    public final Object d(ja3 ja3Var, ut5 ut5Var) throws Throwable {
        ?? w1aVar;
        ?? r1;
        ?? r2;
        String message;
        FileLock fileLockTryLock;
        FileLock fileLock;
        FileInputStream fileInputStream;
        ?? r3;
        ?? r4;
        if (ja3Var instanceof w1a) {
            w1a w1aVar2 = (w1a) ja3Var;
            int i = w1aVar2.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                w1aVar2.B = i - Integer.MIN_VALUE;
                w1aVar = w1aVar2;
            } else {
                w1aVar = new w1a(this, ja3Var);
            }
        } else {
            w1aVar = new w1a(this, ja3Var);
        }
        Object objP = w1aVar.z;
        ?? r5 = w1aVar.B;
        try {
            if (r5 == 0) {
                d26.N(objP);
                v4a v4aVar = this.g;
                boolean zF = v4aVar.f();
                jc3 jc3Var = jc3.q;
                try {
                    if (zF) {
                        FileInputStream fileInputStream2 = new FileInputStream((File) this.h.getValue());
                        try {
                            try {
                                fileLockTryLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                            } catch (Throwable th) {
                                th = th;
                                fileLock = null;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        } catch (IOException e) {
                            String message2 = e.getMessage();
                            if ((message2 == null || !edg.E0(message2, this.f, false)) && ((message = e.getMessage()) == null || !edg.E0(message, "Resource deadlock would occur", false))) {
                                throw e;
                            }
                            fileLockTryLock = null;
                        }
                        try {
                            Boolean boolValueOf = Boolean.valueOf(fileLockTryLock != null);
                            w1aVar.v = v4aVar;
                            w1aVar.w = fileInputStream2;
                            w1aVar.x = fileLockTryLock;
                            w1aVar.y = zF;
                            w1aVar.B = 2;
                            objP = ut5Var.p(boolValueOf, w1aVar);
                            if (objP != jc3Var) {
                                fileLock = fileLockTryLock;
                                w1aVar = v4aVar;
                                r1 = zF;
                                fileInputStream = fileInputStream2;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                nal.g(fileInputStream, null);
                                if (r1 != 0) {
                                    w1aVar.g(null);
                                }
                                return objP;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileLock = fileLockTryLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    } else {
                        Boolean bool = Boolean.FALSE;
                        w1aVar.v = v4aVar;
                        w1aVar.y = zF;
                        w1aVar.B = 1;
                        objP = ut5Var.p(bool, w1aVar);
                        if (objP != jc3Var) {
                            r3 = v4aVar;
                            r4 = zF;
                            if (r4 != 0) {
                                r3.g(null);
                            }
                            return objP;
                        }
                    }
                    return jc3Var;
                } catch (Throwable th3) {
                    th = th3;
                    r2 = v4aVar;
                    r1 = zF;
                }
            } else if (r5 == 1) {
                r1 = w1aVar.y;
                r2 = w1aVar.v;
                try {
                    d26.N(objP);
                    r4 = r1;
                    r3 = r2;
                    if (r4 != 0) {
                        r3.g(null);
                    }
                    return objP;
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                if (r5 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z = w1aVar.y;
                fileLock = w1aVar.x;
                fileInputStream = w1aVar.w;
                v4a v4aVar2 = w1aVar.v;
                try {
                    d26.N(objP);
                    r1 = z;
                    w1aVar = v4aVar2;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    try {
                        nal.g(fileInputStream, null);
                        if (r1 != 0) {
                            w1aVar.g(null);
                        }
                        return objP;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                try {
                    nal.g(r5, th7);
                    throw th8;
                } catch (Throwable th9) {
                    th = th9;
                    r1 = this;
                }
            }
        }
        r2 = w1aVar;
        if (r1 != 0) {
            r2.g(null);
        }
        throw th;
    }

    @Override // defpackage.r57
    public final rg5 e() {
        return this.c;
    }
}
