package defpackage;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class ib5 implements qi2 {
    public final File a;
    public final q9e b;
    public final r57 c;
    public final bf0 d;
    public final AtomicBoolean e;
    public final v4a f;

    public ib5(File file, q9e q9eVar, r57 r57Var, bf0 bf0Var) {
        q9eVar.getClass();
        r57Var.getClass();
        this.a = file;
        this.b = q9eVar;
        this.c = r57Var;
        this.d = bf0Var;
        this.e = new AtomicBoolean(false);
        this.f = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: all -> 0x0080, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:34:0x0071, B:41:0x007f, B:40:0x007c, B:37:0x0077), top: B:50:0x0020, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ib5] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [mo3] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean] */
    public final Object a(mo3 mo3Var, la3 la3Var) throws Throwable {
        gb5 gb5Var;
        ?? F;
        Throwable th;
        eb5 eb5Var;
        ?? r6;
        if (la3Var instanceof gb5) {
            gb5Var = (gb5) la3Var;
            int i = gb5Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                gb5Var.z = i - Integer.MIN_VALUE;
            } else {
                gb5Var = new gb5(this, la3Var);
            }
        } else {
            gb5Var = new gb5(this, la3Var);
        }
        Object obj = gb5Var.x;
        int i2 = gb5Var.z;
        v4a v4aVar = this.f;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = gb5Var.w;
                eb5Var = gb5Var.v;
                try {
                    d26.N(obj);
                    r6 = this;
                    try {
                        eb5Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r6 != 0) {
                        v4aVar.g(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        eb5Var.close();
                    } catch (Throwable th4) {
                        gq4.G(th, th4);
                    }
                    throw th;
                }
            }
            d26.N(obj);
            if (this.e.get()) {
                ds.r("StorageConnection has already been disposed.");
                return null;
            }
            F = v4aVar.f();
            try {
                eb5 eb5Var2 = new eb5(this.a, this.b);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) F);
                    gb5Var.v = eb5Var2;
                    gb5Var.w = F;
                    gb5Var.z = 1;
                    Object objG = mo3Var.g(eb5Var2, boolValueOf, gb5Var);
                    jc3 jc3Var = jc3.q;
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                    obj = objG;
                    r6 = F == true ? 1 : 0;
                    eb5Var = eb5Var2;
                    eb5Var.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r6 != 0) {
                        v4aVar.g(null);
                    }
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    this = F == true ? 1 : 0;
                    eb5Var = eb5Var2;
                    eb5Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (F != 0) {
                    v4aVar.g(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            F = this;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: all -> 0x00f3, IOException -> 0x00f5, TRY_ENTER, TryCatch #8 {IOException -> 0x00f5, all -> 0x00f3, blocks: (B:40:0x00bb, B:42:0x00c1, B:44:0x00c7, B:45:0x00cb, B:47:0x00d1, B:48:0x00d8, B:53:0x00e4, B:60:0x00f2, B:59:0x00ef, B:56:0x00ea), top: B:76:0x0025, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[Catch: all -> 0x00f3, IOException -> 0x00f5, TryCatch #8 {IOException -> 0x00f5, all -> 0x00f3, blocks: (B:40:0x00bb, B:42:0x00c1, B:44:0x00c7, B:45:0x00cb, B:47:0x00d1, B:48:0x00d8, B:53:0x00e4, B:60:0x00f2, B:59:0x00ef, B:56:0x00ea), top: B:76:0x0025, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7 A[Catch: all -> 0x00f3, IOException -> 0x00f5, TryCatch #8 {IOException -> 0x00f5, all -> 0x00f3, blocks: (B:40:0x00bb, B:42:0x00c1, B:44:0x00c7, B:45:0x00cb, B:47:0x00d1, B:48:0x00d8, B:53:0x00e4, B:60:0x00f2, B:59:0x00ef, B:56:0x00ea), top: B:76:0x0025, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb A[Catch: all -> 0x00f3, IOException -> 0x00f5, TryCatch #8 {IOException -> 0x00f5, all -> 0x00f3, blocks: (B:40:0x00bb, B:42:0x00c1, B:44:0x00c7, B:45:0x00cb, B:47:0x00d1, B:48:0x00d8, B:53:0x00e4, B:60:0x00f2, B:59:0x00ef, B:56:0x00ea), top: B:76:0x0025, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[Catch: all -> 0x00f3, IOException -> 0x00f5, TryCatch #8 {IOException -> 0x00f5, all -> 0x00f3, blocks: (B:40:0x00bb, B:42:0x00c1, B:44:0x00c7, B:45:0x00cb, B:47:0x00d1, B:48:0x00d8, B:53:0x00e4, B:60:0x00f2, B:59:0x00ef, B:56:0x00ea), top: B:76:0x0025, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4 A[Catch: all -> 0x00f3, IOException -> 0x00f5, TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x00f5, all -> 0x00f3, blocks: (B:40:0x00bb, B:42:0x00c1, B:44:0x00c7, B:45:0x00cb, B:47:0x00d1, B:48:0x00d8, B:53:0x00e4, B:60:0x00f2, B:59:0x00ef, B:56:0x00ea), top: B:76:0x0025, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe A[Catch: all -> 0x0120, TryCatch #0 {all -> 0x0120, blocks: (B:66:0x00f8, B:68:0x00fe, B:69:0x0101, B:70:0x011f, B:30:0x007b, B:31:0x0095), top: B:76:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [lp3] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4, types: [ut5] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11, types: [v4a] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [t4a] */
    /* JADX WARN: Type inference failed for: r11v9, types: [v4a] */
    /* JADX WARN: Type inference failed for: r1v10, types: [v4a] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [hb5, ja3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.File] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object b(lp3 lp3Var, la3 la3Var) {
        ?? hb5Var;
        ?? file;
        ?? r11;
        ?? r10;
        xb5 xb5Var;
        Throwable th;
        xb5 xb5Var2;
        ?? r1;
        ?? r12;
        if (la3Var instanceof hb5) {
            hb5 hb5Var2 = (hb5) la3Var;
            int i = hb5Var2.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                hb5Var2.B = i - Integer.MIN_VALUE;
                hb5Var = hb5Var2;
            } else {
                hb5Var = new hb5(this, la3Var);
            }
        } else {
            hb5Var = new hb5(this, la3Var);
        }
        ?? r13 = hb5Var.z;
        int i2 = hb5Var.B;
        File file2 = this.a;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            d26.N(r13);
                            if (this.e.get()) {
                                ds.r("StorageConnection has already been disposed.");
                                return null;
                            }
                            File parentFile = file2.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    vbd.t("Unable to create parent directories of ", file2);
                                    return null;
                                }
                            }
                            hb5Var.v = lp3Var;
                            ?? r14 = this.f;
                            hb5Var.w = r14;
                            hb5Var.B = 1;
                            Object objC = r14.c(hb5Var);
                            r10 = lp3Var;
                            r11 = r14;
                            if (objC != jc3Var) {
                            }
                            return jc3Var;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xb5Var2 = hb5Var.y;
                            lp3Var = hb5Var.x;
                            hb5Var = hb5Var.w;
                            try {
                                d26.N(r13);
                                r1 = hb5Var;
                                r12 = lp3Var;
                                try {
                                    xb5Var2.close();
                                    th = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (r12.exists()) {
                                    if (Build.VERSION.SDK_INT >= 26) {
                                        p37.k(r12, file2);
                                    } else if (!r12.renameTo(file2)) {
                                        throw new IOException("File rename failed.");
                                    }
                                }
                                r1.g(null);
                                return woi.a;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    xb5Var2.close();
                                } catch (Throwable th4) {
                                    gq4.G(th, th4);
                                }
                                throw th;
                            }
                        }
                        v4a v4aVar = hb5Var.w;
                        lp3 lp3Var2 = hb5Var.v;
                        d26.N(r13);
                        r11 = v4aVar;
                        r10 = lp3Var2;
                        hb5Var.v = null;
                        hb5Var.w = r11;
                        hb5Var.x = file;
                        hb5Var.y = xb5Var;
                        hb5Var.B = 2;
                        if (r10.p(xb5Var, hb5Var) != jc3Var) {
                            r1 = r11;
                            r12 = file;
                            xb5Var2 = xb5Var;
                            xb5Var2.close();
                            th = null;
                            if (th == null) {
                                throw th;
                            }
                            if (r12.exists()) {
                                if (Build.VERSION.SDK_INT >= 26) {
                                    p37.k(r12, file2);
                                } else if (!r12.renameTo(file2)) {
                                    throw new IOException("File rename failed.");
                                }
                            }
                            r1.g(null);
                            return woi.a;
                        }
                        return jc3Var;
                    } catch (Throwable th5) {
                        hb5Var = r11;
                        lp3Var = file;
                        th = th5;
                        xb5Var2 = xb5Var;
                        xb5Var2.close();
                        throw th;
                    }
                    q9e q9eVar = this.b;
                    q9eVar.getClass();
                    xb5Var = new xb5(file, q9eVar);
                } catch (IOException e) {
                    e = e;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw new IOException("Unable to rename " + file + " to " + file2 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.", e);
                }
                file = new File(file2.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                th = th6;
                r13.g(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            file = lp3Var;
            if (file.exists()) {
                file.delete();
            }
            throw new IOException("Unable to rename " + file + " to " + file2 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.", e);
        } catch (Throwable th7) {
            th = th7;
            r13 = hb5Var;
            r13.g(null);
            throw th;
        }
    }

    @Override // defpackage.qi2
    public final void close() throws JSONException, InterruptedException {
        this.e.set(true);
        this.d.b();
    }
}
