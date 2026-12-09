package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.cinopsys.movieshows.data.worker.SyncWorker;
import com.google.android.gms.common.api.Scope;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class c46 implements mi4 {
    public static final ef8 n = new ef8("GoogleDriveBackup");
    public static final Scope o = new Scope(1, "https://www.googleapis.com/auth/drive.appdata");
    public final wv0 a;
    public final Context b;
    public final da3 c;
    public final g71 d;
    public final d46 e;
    public final n61 f;
    public final ew0 g;
    public final fc0 h;
    public final n5g i;
    public final oyc j;
    public final d2 k;
    public final b46 l;
    public final v4a m;

    public c46(wv0 wv0Var, Context context, da3 da3Var, g71 g71Var, d46 d46Var, n61 n61Var, ew0 ew0Var, fc0 fc0Var) {
        wv0Var.getClass();
        context.getClass();
        da3Var.getClass();
        g71Var.getClass();
        d46Var.getClass();
        n61Var.getClass();
        ew0Var.getClass();
        fc0Var.getClass();
        this.a = wv0Var;
        this.b = context;
        this.c = da3Var;
        this.d = g71Var;
        this.e = d46Var;
        this.f = n61Var;
        this.g = ew0Var;
        this.h = fc0Var;
        n5g n5gVarA = o5g.a(aj4.a);
        this.i = n5gVarA;
        this.j = rn3.s(n5gVarA);
        this.k = new d2(this, (byte) 22);
        this.l = new b46(this, null, (byte) 0);
        this.m = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
    
        if (r8 == r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r8) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.a(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        if (defpackage.bv3.W(600000, r8, r0) == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.k36
            if (r0 == 0) goto L13
            r0 = r8
            k36 r0 = (defpackage.k36) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            k36 r0 = new k36
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            ef8 r2 = defpackage.c46.n
            r3 = 0
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r5) goto L33
            if (r1 != r4) goto L2d
            defpackage.d26.N(r8)
            goto L79
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r3
        L33:
            defpackage.d26.N(r8)
            goto L4a
        L37:
            defpackage.d26.N(r8)
            ef8 r8 = com.cinopsys.movieshows.data.worker.SyncWorker.i
            android.content.Context r8 = r7.b
            ba0 r8 = defpackage.uug.d(r8)
            r0.x = r5
            java.lang.Object r8 = defpackage.bf3.v(r8, r0)
            if (r8 == r6) goto L78
        L4a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L55
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L55:
            cj4 r8 = new cj4
            java.lang.String r1 = "Waiting for sync to complete..."
            r8.<init>(r1)
            n5g r1 = r7.i
            r1.getClass()
            r1.n(r3, r8)
            r2.getClass()
            l36 r8 = new l36
            r1 = 0
            r8.<init>(r7, r3, r1)
            r0.x = r4
            r3 = 600000(0x927c0, double:2.964394E-318)
            java.lang.Object r7 = defpackage.bv3.W(r3, r8, r0)
            if (r7 != r6) goto L79
        L78:
            return r6
        L79:
            r2.getClass()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.b(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:168:0x031d  */
    /* JADX WARN: Code duplicated, block: B:174:0x034e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0378  */
    /* JADX WARN: Code duplicated, block: B:185:0x0391  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:200:0x041b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0433  */
    /* JADX WARN: Code duplicated, block: B:205:0x0439  */
    /* JADX WARN: Code duplicated, block: B:211:0x0449  */
    /* JADX WARN: Code duplicated, block: B:213:0x044f  */
    /* JADX WARN: Code duplicated, block: B:215:0x045f  */
    /* JADX WARN: Code duplicated, block: B:217:0x047d A[PHI: r17
      0x047d: PHI (r17v3 ??) = (r17v13 ??), (r17v6 ??) binds: [B:196:0x03fb, B:216:0x047b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:218:0x047e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0482  */
    /* JADX WARN: Code duplicated, block: B:223:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:226:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    /* JADX WARN: Code duplicated, block: B:59:0x016e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0178 A[Catch: all -> 0x02bc, TryCatch #10 {all -> 0x02bc, blocks: (B:32:0x00f4, B:60:0x0170, B:62:0x0178, B:64:0x017e, B:73:0x01b3, B:77:0x01c1, B:52:0x0152), top: B:232:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:85:0x020a  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x0225  */
    /* JADX WARN: Code duplicated, block: B:95:0x024d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [n61] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25, types: [n61] */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27, types: [n61] */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29, types: [n61] */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v6, types: [n61] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [n61] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [n61] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v4, types: [t4a] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object, java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object, java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, jc3] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, pi4] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, n5g] */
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
    public final Object c(la3 la3Var) {
        m36 m36Var;
        ?? r3;
        Throwable th;
        ?? r8;
        String str;
        ?? r12;
        ?? r4;
        IOException iOException;
        ?? r9;
        ?? r5;
        ?? r13;
        ?? r6;
        Object obj;
        Object obj2;
        ?? r2;
        ?? r7;
        String message;
        long jA;
        String message2;
        long jA2;
        ?? r17;
        f46 f46Var;
        ?? H;
        int i;
        String string;
        boolean zEquals;
        long jA3;
        String str2;
        long jA4;
        List listH;
        f46.a aVar;
        String message3;
        String message4;
        zj4 zj4Var;
        long jA5;
        zj4 zj4Var2;
        long jA6;
        String strA;
        Object obj3;
        v4a v4aVar;
        String str3;
        t4a t4aVar;
        t4a t4aVar2;
        t4a t4aVar3;
        t4a t4aVar4;
        sc2 sc2Var;
        byte[] bArrW;
        String strG;
        gx3 gx3Var;
        iw1 iw1Var;
        byte[] bArr;
        String str4;
        long jA7;
        String str5;
        long j;
        ?? r14;
        ?? r10;
        ?? r11;
        Object objK;
        ?? r15;
        ?? r16;
        ?? r18;
        byte[] bArr2;
        ?? r19;
        int i2;
        if (la3Var instanceof m36) {
            m36Var = (m36) la3Var;
            i2 = m36Var.D;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                int i3 = i2 - Integer.MIN_VALUE;
                m36Var.D = i3;
                r3 = i3;
            } else {
                m36Var = new m36(this, la3Var);
                r3 = i2;
            }
        } else {
            m36Var = new m36(this, la3Var);
            r3 = i2;
        }
        m36 m36Var2 = m36Var;
        Object objJ = m36Var2.B;
        int i4 = m36Var2.D;
        ?? r20 = pi4.a;
        ?? r21 = "NEEDS_CONSENT";
        ?? r110 = "Backup failed";
        g71 g71Var = this.d;
        ef8 ef8Var = n;
        n61 n61Var = this.f;
        ?? r22 = this.i;
        r110 = n61Var;
        ?? r23 = jc3.q;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                switch (i4) {
                                    case 0:
                                        d26.N(objJ);
                                        m36Var2.D = 1;
                                        objJ = this.l.j(m36Var2);
                                        if (objJ != r23) {
                                            zj4Var = (zj4) objJ;
                                            if (zj4Var instanceof yj4) {
                                                r17 = r20;
                                                if (e77.i(zj4Var, xj4.a)) {
                                                    zi4 zi4Var = new zi4("Reconnect Google Drive", true, false);
                                                    r22.getClass();
                                                    r22.n(null, zi4Var);
                                                    gu3 gu3Var = gu3.a;
                                                    jA6 = gu3.A();
                                                    m36Var2.v = null;
                                                    m36Var2.D = 2;
                                                    if (r110.d(jA6, m36Var2, "NEEDS_CONSENT") != r23) {
                                                        return r17;
                                                    }
                                                    return r23;
                                                }
                                                if (zj4Var instanceof wj4) {
                                                    qp3.c();
                                                    return null;
                                                }
                                                zi4 zi4Var2 = new zi4(((wj4) zj4Var).a(), true, true);
                                                r22.getClass();
                                                r22.n(null, zi4Var2);
                                                gu3 gu3Var2 = gu3.a;
                                                jA5 = gu3.A();
                                                m36Var2.v = zj4Var;
                                                m36Var2.D = 3;
                                                if (r110.d(jA5, m36Var2, "TRANSIENT") == r23) {
                                                    return r23;
                                                }
                                                zj4Var2 = zj4Var;
                                                return new ti4(((wj4) zj4Var2).a());
                                            }
                                            strA = ((yj4) zj4Var).a();
                                            try {
                                                wi4 wi4Var = new wi4("Preparing backup...");
                                                try {
                                                    r22.getClass();
                                                    r3 = 0;
                                                    obj = null;
                                                    obj3 = null;
                                                    r3 = 0;
                                                    try {
                                                        try {
                                                            r22.n(null, wi4Var);
                                                            v4aVar = g71Var.i.d;
                                                            m36Var2.v = strA;
                                                            m36Var2.w = v4aVar;
                                                            m36Var2.D = 4;
                                                            if (v4aVar.c(m36Var2) != r23) {
                                                                str3 = strA;
                                                                t4aVar = v4aVar;
                                                                wv0 wv0Var = this.a;
                                                                m36Var2.v = str3;
                                                                m36Var2.w = t4aVar;
                                                                m36Var2.D = 5;
                                                                try {
                                                                    t4aVar3 = t4aVar;
                                                                    try {
                                                                        try {
                                                                            objJ = g71Var.i.a(new p61(wv0Var, g71Var, null), m36Var2);
                                                                            if (objJ != r23) {
                                                                                t4aVar4 = t4aVar3;
                                                                                sc2Var = (sc2) objJ;
                                                                                if (ez1.D(sc2Var) != 0 && sc2Var.c() == null) {
                                                                                    ef8Var.getClass();
                                                                                    xi4 xi4Var = xi4.a;
                                                                                    r22.getClass();
                                                                                    r22.n(null, xi4Var);
                                                                                    ri4 ri4Var = ri4.a;
                                                                                    t4aVar4.g(null);
                                                                                    return ri4Var;
                                                                                }
                                                                                wi4 wi4Var2 = new wi4("Uploading to Google Drive...");
                                                                                try {
                                                                                    r22.getClass();
                                                                                    try {
                                                                                        r22.n(null, wi4Var2);
                                                                                        g71Var.getClass();
                                                                                        dp1 dp1Var = new dp1();
                                                                                        g71.r(sc2Var, dp1Var);
                                                                                        String str6 = str3;
                                                                                        bArrW = dp1Var.w(dp1Var.t);
                                                                                        strG = ez1.G(sc2Var);
                                                                                        ja3 ja3Var = null;
                                                                                        try {
                                                                                            try {
                                                                                                t4aVar4.g(null);
                                                                                                ay3 ay3Var = xc4.a;
                                                                                                gx3Var = gx3.u;
                                                                                                r21 = "NEEDS_CONSENT";
                                                                                                str = "Backup failed";
                                                                                                r21 = r23;
                                                                                                r110 = r110;
                                                                                                r110 = r20;
                                                                                                try {
                                                                                                    iw1Var = new iw1(this, str6, bArrW, ja3Var, (byte) 8);
                                                                                                    r3 = 0;
                                                                                                    try {
                                                                                                        m36Var2.v = null;
                                                                                                        m36Var2.w = bArrW;
                                                                                                        m36Var2.x = strG;
                                                                                                        m36Var2.D = 6;
                                                                                                        if (i53.T(gx3Var, iw1Var, m36Var2) != r21) {
                                                                                                            return r21;
                                                                                                        }
                                                                                                        bArr = bArrW;
                                                                                                        str4 = strG;
                                                                                                        r3 = r3;
                                                                                                        r21 = r21;
                                                                                                        r110 = r110;
                                                                                                        r110 = r110;
                                                                                                        r21 = r21;
                                                                                                        gu3 gu3Var3 = gu3.a;
                                                                                                        jA7 = gu3.A();
                                                                                                        m36Var2.v = r3;
                                                                                                        m36Var2.w = bArr;
                                                                                                        m36Var2.x = str4;
                                                                                                        m36Var2.z = jA7;
                                                                                                        m36Var2.D = 7;
                                                                                                        if (r110.l(jA7, m36Var2) == r21) {
                                                                                                            return r21;
                                                                                                        }
                                                                                                        str5 = str4;
                                                                                                        j = jA7;
                                                                                                        r11 = r3;
                                                                                                        r10 = r21;
                                                                                                        r14 = r110;
                                                                                                        long length = bArr.length;
                                                                                                        m36Var2.v = r11;
                                                                                                        m36Var2.w = bArr;
                                                                                                        m36Var2.x = str5;
                                                                                                        m36Var2.z = j;
                                                                                                        m36Var2.D = 8;
                                                                                                        objK = r14.k(length, m36Var2);
                                                                                                        r18 = r11;
                                                                                                        r16 = r10;
                                                                                                        r15 = r14;
                                                                                                        if (objK == r10) {
                                                                                                            return r10;
                                                                                                        }
                                                                                                        m36Var2.v = r18;
                                                                                                        m36Var2.w = bArr;
                                                                                                        m36Var2.x = str5;
                                                                                                        m36Var2.z = j;
                                                                                                        m36Var2.D = 9;
                                                                                                        if (r15.e(j, m36Var2) == r16) {
                                                                                                            return r16;
                                                                                                        }
                                                                                                        bArr2 = bArr;
                                                                                                        r19 = r18;
                                                                                                        yi4 yi4Var = yi4.a;
                                                                                                        r22.getClass();
                                                                                                        r22.n(r19, yi4Var);
                                                                                                        int length2 = bArr2.length;
                                                                                                        ef8Var.getClass();
                                                                                                        return si4.a;
                                                                                                    } catch (g46 e) {
                                                                                                        e = e;
                                                                                                        r20 = "Reconnect Google Drive";
                                                                                                        r23 = "Drive backup failed: ";
                                                                                                        f46Var = e.t;
                                                                                                        if (f46Var != null) {
                                                                                                            H = r3;
                                                                                                        } else {
                                                                                                            H = r3;
                                                                                                        }
                                                                                                        if (H == 0) {
                                                                                                            H = "";
                                                                                                        }
                                                                                                        ?? sb = new StringBuilder("HTTP ");
                                                                                                        i = e.q;
                                                                                                        sb.append(i);
                                                                                                        sb.append(" ");
                                                                                                        sb.append(H);
                                                                                                        string = xcg.y1(sb.toString()).toString();
                                                                                                        leg.X0(ef8Var.a, r3, bjb.p(r23, string), false);
                                                                                                        if (i == 401) {
                                                                                                            zi4 zi4Var3 = new zi4(r20, true, false);
                                                                                                            r22.getClass();
                                                                                                            r22.n(r3, zi4Var3);
                                                                                                            gu3 gu3Var4 = gu3.a;
                                                                                                            jA4 = gu3.A();
                                                                                                            m36Var2.v = r3;
                                                                                                            m36Var2.w = r3;
                                                                                                            m36Var2.x = r3;
                                                                                                            m36Var2.y = r3;
                                                                                                            m36Var2.D = 10;
                                                                                                            r17 = r110;
                                                                                                            if (r110.d(jA4, m36Var2, r21) == r21) {
                                                                                                                return r21;
                                                                                                            }
                                                                                                            return r17;
                                                                                                        }
                                                                                                        zEquals = H.equals("storageQuotaExceeded");
                                                                                                        zi4 zi4Var4 = new zi4(string, true, !zEquals);
                                                                                                        r22.getClass();
                                                                                                        r22.n(r3, zi4Var4);
                                                                                                        gu3 gu3Var5 = gu3.a;
                                                                                                        jA3 = gu3.A();
                                                                                                        str2 = zEquals ? "QUOTA" : "TRANSIENT";
                                                                                                        m36Var2.v = r3;
                                                                                                        m36Var2.w = r3;
                                                                                                        m36Var2.x = r3;
                                                                                                        m36Var2.y = string;
                                                                                                        m36Var2.A = zEquals;
                                                                                                        m36Var2.D = 11;
                                                                                                        if (r110.d(jA3, m36Var2, str2) == r21) {
                                                                                                            return r21;
                                                                                                        }
                                                                                                        return zEquals ? new qi4(string) : new ti4(string);
                                                                                                    } catch (IOException e2) {
                                                                                                        e = e2;
                                                                                                        r23 = "Drive backup failed: ";
                                                                                                        iOException = e;
                                                                                                        r6 = r3;
                                                                                                        r5 = r23;
                                                                                                        r9 = r21;
                                                                                                        r13 = r110;
                                                                                                        leg.X0(ef8Var.a, r6, r5.concat(iOException.getClass().getSimpleName()), false);
                                                                                                        message2 = iOException.getMessage();
                                                                                                        if (message2 == null) {
                                                                                                            message2 = str;
                                                                                                        }
                                                                                                        zi4 zi4Var5 = new zi4(message2, true, true);
                                                                                                        r22.getClass();
                                                                                                        r22.n(r6, zi4Var5);
                                                                                                        gu3 gu3Var6 = gu3.a;
                                                                                                        jA2 = gu3.A();
                                                                                                        m36Var2.v = r6;
                                                                                                        m36Var2.w = iOException;
                                                                                                        m36Var2.x = r6;
                                                                                                        m36Var2.D = 12;
                                                                                                        if (r13.d(jA2, m36Var2, "TRANSIENT") == r9) {
                                                                                                            return r9;
                                                                                                        }
                                                                                                        message3 = iOException.getMessage();
                                                                                                        if (message3 == null) {
                                                                                                            message3 = iOException.getClass().getSimpleName();
                                                                                                        }
                                                                                                        return new ti4(message3);
                                                                                                    }
                                                                                                } catch (g46 e3) {
                                                                                                    e = e3;
                                                                                                    r3 = 0;
                                                                                                    r20 = "Reconnect Google Drive";
                                                                                                    r23 = "Drive backup failed: ";
                                                                                                    f46Var = e.t;
                                                                                                    if (f46Var != null || (listH = f46Var.h()) == null || (aVar = (f46.a) ql2.M0(listH)) == null) {
                                                                                                        H = r3;
                                                                                                    } else {
                                                                                                        H = aVar.h();
                                                                                                    }
                                                                                                    if (H == 0) {
                                                                                                        H = "";
                                                                                                    }
                                                                                                    ?? sb2 = new StringBuilder("HTTP ");
                                                                                                    i = e.q;
                                                                                                    sb2.append(i);
                                                                                                    sb2.append(" ");
                                                                                                    sb2.append(H);
                                                                                                    string = xcg.y1(sb2.toString()).toString();
                                                                                                    leg.X0(ef8Var.a, r3, bjb.p(r23, string), false);
                                                                                                    if (i == 401) {
                                                                                                        zi4 zi4Var6 = new zi4(r20, true, false);
                                                                                                        r22.getClass();
                                                                                                        r22.n(r3, zi4Var6);
                                                                                                        gu3 gu3Var7 = gu3.a;
                                                                                                        jA4 = gu3.A();
                                                                                                        m36Var2.v = r3;
                                                                                                        m36Var2.w = r3;
                                                                                                        m36Var2.x = r3;
                                                                                                        m36Var2.y = r3;
                                                                                                        m36Var2.D = 10;
                                                                                                        r17 = r110;
                                                                                                        if (r110.d(jA4, m36Var2, r21) == r21) {
                                                                                                            return r21;
                                                                                                        }
                                                                                                        return r17;
                                                                                                    }
                                                                                                    zEquals = H.equals("storageQuotaExceeded");
                                                                                                    zi4 zi4Var7 = new zi4(string, true, !zEquals);
                                                                                                    r22.getClass();
                                                                                                    r22.n(r3, zi4Var7);
                                                                                                    gu3 gu3Var8 = gu3.a;
                                                                                                    jA3 = gu3.A();
                                                                                                    if (zEquals) {
                                                                                                    }
                                                                                                    m36Var2.v = r3;
                                                                                                    m36Var2.w = r3;
                                                                                                    m36Var2.x = r3;
                                                                                                    m36Var2.y = string;
                                                                                                    m36Var2.A = zEquals;
                                                                                                    m36Var2.D = 11;
                                                                                                    if (r110.d(jA3, m36Var2, str2) == r21) {
                                                                                                        return r21;
                                                                                                    }
                                                                                                    if (zEquals) {
                                                                                                    }
                                                                                                } catch (IOException e4) {
                                                                                                    e = e4;
                                                                                                    r3 = 0;
                                                                                                    r23 = "Drive backup failed: ";
                                                                                                    iOException = e;
                                                                                                    r6 = r3;
                                                                                                    r5 = r23;
                                                                                                    r9 = r21;
                                                                                                    r13 = r110;
                                                                                                    leg.X0(ef8Var.a, r6, r5.concat(iOException.getClass().getSimpleName()), false);
                                                                                                    message2 = iOException.getMessage();
                                                                                                    if (message2 == null) {
                                                                                                        message2 = str;
                                                                                                    }
                                                                                                    zi4 zi4Var8 = new zi4(message2, true, true);
                                                                                                    r22.getClass();
                                                                                                    r22.n(r6, zi4Var8);
                                                                                                    gu3 gu3Var9 = gu3.a;
                                                                                                    jA2 = gu3.A();
                                                                                                    m36Var2.v = r6;
                                                                                                    m36Var2.w = iOException;
                                                                                                    m36Var2.x = r6;
                                                                                                    m36Var2.D = 12;
                                                                                                    if (r13.d(jA2, m36Var2, "TRANSIENT") == r9) {
                                                                                                        return r9;
                                                                                                    }
                                                                                                    message3 = iOException.getMessage();
                                                                                                    if (message3 == null) {
                                                                                                        message3 = iOException.getClass().getSimpleName();
                                                                                                    }
                                                                                                    return new ti4(message3);
                                                                                                } catch (Throwable th2) {
                                                                                                    th = th2;
                                                                                                    r3 = 0;
                                                                                                    th = th;
                                                                                                    r4 = r3;
                                                                                                    r8 = r21;
                                                                                                    r12 = r110;
                                                                                                    leg.g0(ef8Var.a, "Drive backup failed", th);
                                                                                                    message = th.getMessage();
                                                                                                    if (message == null) {
                                                                                                        message = str;
                                                                                                    }
                                                                                                    zi4 zi4Var9 = new zi4(message, true, true);
                                                                                                    r22.getClass();
                                                                                                    r22.n(r4, zi4Var9);
                                                                                                    gu3 gu3Var10 = gu3.a;
                                                                                                    jA = gu3.A();
                                                                                                    m36Var2.v = r4;
                                                                                                    m36Var2.w = th;
                                                                                                    m36Var2.x = r4;
                                                                                                    m36Var2.D = 13;
                                                                                                    if (r12.d(jA, m36Var2, "TRANSIENT") == r8) {
                                                                                                        return r8;
                                                                                                    }
                                                                                                    message4 = th.getMessage();
                                                                                                    if (message4 == null) {
                                                                                                        message4 = th.getClass().getSimpleName();
                                                                                                    }
                                                                                                    return new ti4(message4);
                                                                                                }
                                                                                            } catch (CancellationException e5) {
                                                                                                e = e5;
                                                                                                obj = null;
                                                                                                if (r22.getValue() instanceof wi4) {
                                                                                                    r22.n(obj, aj4.a);
                                                                                                }
                                                                                                throw e;
                                                                                            }
                                                                                        } catch (g46 e6) {
                                                                                            e = e6;
                                                                                            obj3 = null;
                                                                                            r3 = obj3;
                                                                                            r21 = r23;
                                                                                            r110 = r20;
                                                                                            r20 = "Reconnect Google Drive";
                                                                                            r23 = "Drive backup failed: ";
                                                                                            f46Var = e.t;
                                                                                            if (f46Var != null) {
                                                                                                H = r3;
                                                                                            } else {
                                                                                                H = r3;
                                                                                            }
                                                                                            if (H == 0) {
                                                                                                H = "";
                                                                                            }
                                                                                            ?? sb3 = new StringBuilder("HTTP ");
                                                                                            i = e.q;
                                                                                            sb3.append(i);
                                                                                            sb3.append(" ");
                                                                                            sb3.append(H);
                                                                                            string = xcg.y1(sb3.toString()).toString();
                                                                                            leg.X0(ef8Var.a, r3, bjb.p(r23, string), false);
                                                                                            if (i == 401) {
                                                                                                zi4 zi4Var10 = new zi4(r20, true, false);
                                                                                                r22.getClass();
                                                                                                r22.n(r3, zi4Var10);
                                                                                                gu3 gu3Var11 = gu3.a;
                                                                                                jA4 = gu3.A();
                                                                                                m36Var2.v = r3;
                                                                                                m36Var2.w = r3;
                                                                                                m36Var2.x = r3;
                                                                                                m36Var2.y = r3;
                                                                                                m36Var2.D = 10;
                                                                                                r17 = r110;
                                                                                                if (r110.d(jA4, m36Var2, r21) == r21) {
                                                                                                    return r21;
                                                                                                }
                                                                                                return r17;
                                                                                            }
                                                                                            zEquals = H.equals("storageQuotaExceeded");
                                                                                            zi4 zi4Var11 = new zi4(string, true, !zEquals);
                                                                                            r22.getClass();
                                                                                            r22.n(r3, zi4Var11);
                                                                                            gu3 gu3Var12 = gu3.a;
                                                                                            jA3 = gu3.A();
                                                                                            if (zEquals) {
                                                                                            }
                                                                                            m36Var2.v = r3;
                                                                                            m36Var2.w = r3;
                                                                                            m36Var2.x = r3;
                                                                                            m36Var2.y = string;
                                                                                            m36Var2.A = zEquals;
                                                                                            m36Var2.D = 11;
                                                                                            if (r110.d(jA3, m36Var2, str2) == r21) {
                                                                                                return r21;
                                                                                            }
                                                                                            if (zEquals) {
                                                                                            }
                                                                                        } catch (IOException e7) {
                                                                                            e = e7;
                                                                                            r3 = 0;
                                                                                            r21 = r23;
                                                                                            r23 = "Drive backup failed: ";
                                                                                            str = "Backup failed";
                                                                                            r110 = r110;
                                                                                            iOException = e;
                                                                                            r6 = r3;
                                                                                            r5 = r23;
                                                                                            r9 = r21;
                                                                                            r13 = r110;
                                                                                            leg.X0(ef8Var.a, r6, r5.concat(iOException.getClass().getSimpleName()), false);
                                                                                            message2 = iOException.getMessage();
                                                                                            if (message2 == null) {
                                                                                                message2 = str;
                                                                                            }
                                                                                            zi4 zi4Var12 = new zi4(message2, true, true);
                                                                                            r22.getClass();
                                                                                            r22.n(r6, zi4Var12);
                                                                                            gu3 gu3Var13 = gu3.a;
                                                                                            jA2 = gu3.A();
                                                                                            m36Var2.v = r6;
                                                                                            m36Var2.w = iOException;
                                                                                            m36Var2.x = r6;
                                                                                            m36Var2.D = 12;
                                                                                            if (r13.d(jA2, m36Var2, "TRANSIENT") == r9) {
                                                                                                return r9;
                                                                                            }
                                                                                            message3 = iOException.getMessage();
                                                                                            if (message3 == null) {
                                                                                                message3 = iOException.getClass().getSimpleName();
                                                                                            }
                                                                                            return new ti4(message3);
                                                                                        } catch (Throwable th3) {
                                                                                            th = th3;
                                                                                            r3 = 0;
                                                                                            r21 = r23;
                                                                                            str = "Backup failed";
                                                                                            r110 = r110;
                                                                                            th = th;
                                                                                            r4 = r3;
                                                                                            r8 = r21;
                                                                                            r12 = r110;
                                                                                            leg.g0(ef8Var.a, "Drive backup failed", th);
                                                                                            message = th.getMessage();
                                                                                            if (message == null) {
                                                                                                message = str;
                                                                                            }
                                                                                            zi4 zi4Var13 = new zi4(message, true, true);
                                                                                            r22.getClass();
                                                                                            r22.n(r4, zi4Var13);
                                                                                            gu3 gu3Var14 = gu3.a;
                                                                                            jA = gu3.A();
                                                                                            m36Var2.v = r4;
                                                                                            m36Var2.w = th;
                                                                                            m36Var2.x = r4;
                                                                                            m36Var2.D = 13;
                                                                                            if (r12.d(jA, m36Var2, "TRANSIENT") == r8) {
                                                                                                return r8;
                                                                                            }
                                                                                            message4 = th.getMessage();
                                                                                            if (message4 == null) {
                                                                                                message4 = th.getClass().getSimpleName();
                                                                                            }
                                                                                            return new ti4(message4);
                                                                                        }
                                                                                    } catch (Throwable th4) {
                                                                                        th = th4;
                                                                                        obj2 = null;
                                                                                        r7 = t4aVar4;
                                                                                        r2 = r7;
                                                                                        r2.g(obj2);
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Throwable th5) {
                                                                                    th = th5;
                                                                                    obj2 = null;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            obj2 = null;
                                                                            t4aVar2 = t4aVar3;
                                                                            r2 = t4aVar2;
                                                                            r2.g(obj2);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        obj2 = null;
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    t4aVar2 = t4aVar;
                                                                    obj2 = null;
                                                                }
                                                            }
                                                        } catch (CancellationException e8) {
                                                            e = e8;
                                                            if (r22.getValue() instanceof wi4) {
                                                                r22.n(obj, aj4.a);
                                                            }
                                                            throw e;
                                                        }
                                                    } catch (g46 e9) {
                                                        e = e9;
                                                        r3 = obj3;
                                                        r21 = r23;
                                                        r110 = r20;
                                                        r20 = "Reconnect Google Drive";
                                                        r23 = "Drive backup failed: ";
                                                        f46Var = e.t;
                                                        if (f46Var != null) {
                                                            H = r3;
                                                        } else {
                                                            H = r3;
                                                        }
                                                        if (H == 0) {
                                                            H = "";
                                                        }
                                                        ?? sb4 = new StringBuilder("HTTP ");
                                                        i = e.q;
                                                        sb4.append(i);
                                                        sb4.append(" ");
                                                        sb4.append(H);
                                                        string = xcg.y1(sb4.toString()).toString();
                                                        leg.X0(ef8Var.a, r3, bjb.p(r23, string), false);
                                                        if (i == 401) {
                                                            zi4 zi4Var14 = new zi4(r20, true, false);
                                                            r22.getClass();
                                                            r22.n(r3, zi4Var14);
                                                            gu3 gu3Var15 = gu3.a;
                                                            jA4 = gu3.A();
                                                            m36Var2.v = r3;
                                                            m36Var2.w = r3;
                                                            m36Var2.x = r3;
                                                            m36Var2.y = r3;
                                                            m36Var2.D = 10;
                                                            r17 = r110;
                                                            if (r110.d(jA4, m36Var2, r21) == r21) {
                                                                return r21;
                                                            }
                                                            return r17;
                                                        }
                                                        zEquals = H.equals("storageQuotaExceeded");
                                                        zi4 zi4Var15 = new zi4(string, true, !zEquals);
                                                        r22.getClass();
                                                        r22.n(r3, zi4Var15);
                                                        gu3 gu3Var16 = gu3.a;
                                                        jA3 = gu3.A();
                                                        if (zEquals) {
                                                        }
                                                        m36Var2.v = r3;
                                                        m36Var2.w = r3;
                                                        m36Var2.x = r3;
                                                        m36Var2.y = string;
                                                        m36Var2.A = zEquals;
                                                        m36Var2.D = 11;
                                                        if (r110.d(jA3, m36Var2, str2) == r21) {
                                                            return r21;
                                                        }
                                                        if (zEquals) {
                                                        }
                                                    } catch (IOException e10) {
                                                        e = e10;
                                                        r21 = r23;
                                                        r23 = "Drive backup failed: ";
                                                        str = "Backup failed";
                                                        r110 = r110;
                                                        iOException = e;
                                                        r6 = r3;
                                                        r5 = r23;
                                                        r9 = r21;
                                                        r13 = r110;
                                                        leg.X0(ef8Var.a, r6, r5.concat(iOException.getClass().getSimpleName()), false);
                                                        message2 = iOException.getMessage();
                                                        if (message2 == null) {
                                                            message2 = str;
                                                        }
                                                        zi4 zi4Var16 = new zi4(message2, true, true);
                                                        r22.getClass();
                                                        r22.n(r6, zi4Var16);
                                                        gu3 gu3Var17 = gu3.a;
                                                        jA2 = gu3.A();
                                                        m36Var2.v = r6;
                                                        m36Var2.w = iOException;
                                                        m36Var2.x = r6;
                                                        m36Var2.D = 12;
                                                        if (r13.d(jA2, m36Var2, "TRANSIENT") == r9) {
                                                            return r9;
                                                        }
                                                        message3 = iOException.getMessage();
                                                        if (message3 == null) {
                                                            message3 = iOException.getClass().getSimpleName();
                                                        }
                                                        return new ti4(message3);
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        r21 = r23;
                                                        str = "Backup failed";
                                                        r110 = r110;
                                                        th = th;
                                                        r4 = r3;
                                                        r8 = r21;
                                                        r12 = r110;
                                                        leg.g0(ef8Var.a, "Drive backup failed", th);
                                                        message = th.getMessage();
                                                        if (message == null) {
                                                            message = str;
                                                        }
                                                        zi4 zi4Var17 = new zi4(message, true, true);
                                                        r22.getClass();
                                                        r22.n(r4, zi4Var17);
                                                        gu3 gu3Var18 = gu3.a;
                                                        jA = gu3.A();
                                                        m36Var2.v = r4;
                                                        m36Var2.w = th;
                                                        m36Var2.x = r4;
                                                        m36Var2.D = 13;
                                                        if (r12.d(jA, m36Var2, "TRANSIENT") == r8) {
                                                            return r8;
                                                        }
                                                        message4 = th.getMessage();
                                                        if (message4 == null) {
                                                            message4 = th.getClass().getSimpleName();
                                                        }
                                                        return new ti4(message4);
                                                    }
                                                } catch (g46 e11) {
                                                    e = e11;
                                                    obj3 = null;
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    r3 = 0;
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    r3 = 0;
                                                }
                                            } catch (IOException e13) {
                                                e = e13;
                                                r21 = r23;
                                                r23 = "Drive backup failed: ";
                                                str = "Backup failed";
                                                r110 = r110;
                                                r3 = 0;
                                                iOException = e;
                                                r6 = r3;
                                                r5 = r23;
                                                r9 = r21;
                                                r13 = r110;
                                                leg.X0(ef8Var.a, r6, r5.concat(iOException.getClass().getSimpleName()), false);
                                                message2 = iOException.getMessage();
                                                if (message2 == null) {
                                                    message2 = str;
                                                }
                                                zi4 zi4Var18 = new zi4(message2, true, true);
                                                r22.getClass();
                                                r22.n(r6, zi4Var18);
                                                gu3 gu3Var19 = gu3.a;
                                                jA2 = gu3.A();
                                                m36Var2.v = r6;
                                                m36Var2.w = iOException;
                                                m36Var2.x = r6;
                                                m36Var2.D = 12;
                                                if (r13.d(jA2, m36Var2, "TRANSIENT") == r9) {
                                                    return r9;
                                                }
                                                message3 = iOException.getMessage();
                                                if (message3 == null) {
                                                    message3 = iOException.getClass().getSimpleName();
                                                }
                                                return new ti4(message3);
                                            } catch (Throwable th11) {
                                                th = th11;
                                                r21 = r23;
                                                str = "Backup failed";
                                                r110 = r110;
                                                r3 = 0;
                                                th = th;
                                                r4 = r3;
                                                r8 = r21;
                                                r12 = r110;
                                                leg.g0(ef8Var.a, "Drive backup failed", th);
                                                message = th.getMessage();
                                                if (message == null) {
                                                    message = str;
                                                }
                                                zi4 zi4Var19 = new zi4(message, true, true);
                                                r22.getClass();
                                                r22.n(r4, zi4Var19);
                                                gu3 gu3Var110 = gu3.a;
                                                jA = gu3.A();
                                                m36Var2.v = r4;
                                                m36Var2.w = th;
                                                m36Var2.x = r4;
                                                m36Var2.D = 13;
                                                if (r12.d(jA, m36Var2, "TRANSIENT") == r8) {
                                                    return r8;
                                                }
                                                message4 = th.getMessage();
                                                if (message4 == null) {
                                                    message4 = th.getClass().getSimpleName();
                                                }
                                                return new ti4(message4);
                                            }
                                        }
                                        return r23;
                                    case 1:
                                        d26.N(objJ);
                                        zj4Var = (zj4) objJ;
                                        if (zj4Var instanceof yj4) {
                                            r17 = r20;
                                            if (e77.i(zj4Var, xj4.a)) {
                                                zi4 zi4Var20 = new zi4("Reconnect Google Drive", true, false);
                                                r22.getClass();
                                                r22.n(null, zi4Var20);
                                                gu3 gu3Var20 = gu3.a;
                                                jA6 = gu3.A();
                                                m36Var2.v = null;
                                                m36Var2.D = 2;
                                                if (r110.d(jA6, m36Var2, "NEEDS_CONSENT") != r23) {
                                                    return r17;
                                                }
                                                return r23;
                                            }
                                            if (zj4Var instanceof wj4) {
                                                qp3.c();
                                                return null;
                                            }
                                            zi4 zi4Var21 = new zi4(((wj4) zj4Var).a(), true, true);
                                            r22.getClass();
                                            r22.n(null, zi4Var21);
                                            gu3 gu3Var21 = gu3.a;
                                            jA5 = gu3.A();
                                            m36Var2.v = zj4Var;
                                            m36Var2.D = 3;
                                            if (r110.d(jA5, m36Var2, "TRANSIENT") == r23) {
                                                return r23;
                                            }
                                            zj4Var2 = zj4Var;
                                            return new ti4(((wj4) zj4Var2).a());
                                        }
                                        strA = ((yj4) zj4Var).a();
                                        wi4 wi4Var3 = new wi4("Preparing backup...");
                                        r22.getClass();
                                        r3 = 0;
                                        obj = null;
                                        obj3 = null;
                                        r3 = 0;
                                        r22.n(null, wi4Var3);
                                        v4aVar = g71Var.i.d;
                                        m36Var2.v = strA;
                                        m36Var2.w = v4aVar;
                                        m36Var2.D = 4;
                                        if (v4aVar.c(m36Var2) != r23) {
                                            str3 = strA;
                                            t4aVar = v4aVar;
                                            wv0 wv0Var2 = this.a;
                                            m36Var2.v = str3;
                                            m36Var2.w = t4aVar;
                                            m36Var2.D = 5;
                                            t4aVar3 = t4aVar;
                                            objJ = g71Var.i.a(new p61(wv0Var2, g71Var, null), m36Var2);
                                            if (objJ != r23) {
                                                t4aVar4 = t4aVar3;
                                                sc2Var = (sc2) objJ;
                                                if (ez1.D(sc2Var) != 0) {
                                                    break;
                                                }
                                                wi4 wi4Var4 = new wi4("Uploading to Google Drive...");
                                                r22.getClass();
                                                r22.n(null, wi4Var4);
                                                g71Var.getClass();
                                                dp1 dp1Var2 = new dp1();
                                                g71.r(sc2Var, dp1Var2);
                                                String str7 = str3;
                                                bArrW = dp1Var2.w(dp1Var2.t);
                                                strG = ez1.G(sc2Var);
                                                ja3 ja3Var2 = null;
                                                t4aVar4.g(null);
                                                ay3 ay3Var2 = xc4.a;
                                                gx3Var = gx3.u;
                                                r21 = "NEEDS_CONSENT";
                                                str = "Backup failed";
                                                r21 = r23;
                                                r110 = r110;
                                                r110 = r20;
                                                iw1Var = new iw1(this, str7, bArrW, ja3Var2, (byte) 8);
                                                r3 = 0;
                                                m36Var2.v = null;
                                                m36Var2.w = bArrW;
                                                m36Var2.x = strG;
                                                m36Var2.D = 6;
                                                if (i53.T(gx3Var, iw1Var, m36Var2) != r21) {
                                                    return r21;
                                                }
                                                bArr = bArrW;
                                                str4 = strG;
                                                r3 = r3;
                                                r21 = r21;
                                                r110 = r110;
                                                r110 = r110;
                                                r21 = r21;
                                                gu3 gu3Var22 = gu3.a;
                                                jA7 = gu3.A();
                                                m36Var2.v = r3;
                                                m36Var2.w = bArr;
                                                m36Var2.x = str4;
                                                m36Var2.z = jA7;
                                                m36Var2.D = 7;
                                                if (r110.l(jA7, m36Var2) == r21) {
                                                    return r21;
                                                }
                                                str5 = str4;
                                                j = jA7;
                                                r11 = r3;
                                                r10 = r21;
                                                r14 = r110;
                                                long length3 = bArr.length;
                                                m36Var2.v = r11;
                                                m36Var2.w = bArr;
                                                m36Var2.x = str5;
                                                m36Var2.z = j;
                                                m36Var2.D = 8;
                                                objK = r14.k(length3, m36Var2);
                                                r18 = r11;
                                                r16 = r10;
                                                r15 = r14;
                                                if (objK == r10) {
                                                    return r10;
                                                }
                                                m36Var2.v = r18;
                                                m36Var2.w = bArr;
                                                m36Var2.x = str5;
                                                m36Var2.z = j;
                                                m36Var2.D = 9;
                                                if (r15.e(j, m36Var2) == r16) {
                                                    return r16;
                                                }
                                                bArr2 = bArr;
                                                r19 = r18;
                                                yi4 yi4Var2 = yi4.a;
                                                r22.getClass();
                                                r22.n(r19, yi4Var2);
                                                int length4 = bArr2.length;
                                                ef8Var.getClass();
                                                return si4.a;
                                            }
                                        }
                                        return r23;
                                    case 2:
                                        d26.N(objJ);
                                        return r20;
                                    case 3:
                                        zj4Var2 = (zj4) m36Var2.v;
                                        d26.N(objJ);
                                        return new ti4(((wj4) zj4Var2).a());
                                    case 4:
                                        t4a t4aVar5 = (t4a) m36Var2.w;
                                        str3 = (String) m36Var2.v;
                                        d26.N(objJ);
                                        t4aVar = t4aVar5;
                                        wv0 wv0Var3 = this.a;
                                        m36Var2.v = str3;
                                        m36Var2.w = t4aVar;
                                        m36Var2.D = 5;
                                        t4aVar3 = t4aVar;
                                        objJ = g71Var.i.a(new p61(wv0Var3, g71Var, null), m36Var2);
                                        if (objJ != r23) {
                                            t4aVar4 = t4aVar3;
                                            sc2Var = (sc2) objJ;
                                            if (ez1.D(sc2Var) != 0) {
                                                break;
                                            }
                                            wi4 wi4Var5 = new wi4("Uploading to Google Drive...");
                                            r22.getClass();
                                            r22.n(null, wi4Var5);
                                            g71Var.getClass();
                                            dp1 dp1Var3 = new dp1();
                                            g71.r(sc2Var, dp1Var3);
                                            String str8 = str3;
                                            bArrW = dp1Var3.w(dp1Var3.t);
                                            strG = ez1.G(sc2Var);
                                            ja3 ja3Var3 = null;
                                            t4aVar4.g(null);
                                            ay3 ay3Var3 = xc4.a;
                                            gx3Var = gx3.u;
                                            r21 = "NEEDS_CONSENT";
                                            str = "Backup failed";
                                            r21 = r23;
                                            r110 = r110;
                                            r110 = r20;
                                            iw1Var = new iw1(this, str8, bArrW, ja3Var3, (byte) 8);
                                            r3 = 0;
                                            m36Var2.v = null;
                                            m36Var2.w = bArrW;
                                            m36Var2.x = strG;
                                            m36Var2.D = 6;
                                            if (i53.T(gx3Var, iw1Var, m36Var2) != r21) {
                                                return r21;
                                            }
                                            bArr = bArrW;
                                            str4 = strG;
                                            r3 = r3;
                                            r21 = r21;
                                            r110 = r110;
                                            r110 = r110;
                                            r21 = r21;
                                            gu3 gu3Var23 = gu3.a;
                                            jA7 = gu3.A();
                                            m36Var2.v = r3;
                                            m36Var2.w = bArr;
                                            m36Var2.x = str4;
                                            m36Var2.z = jA7;
                                            m36Var2.D = 7;
                                            if (r110.l(jA7, m36Var2) == r21) {
                                                return r21;
                                            }
                                            str5 = str4;
                                            j = jA7;
                                            r11 = r3;
                                            r10 = r21;
                                            r14 = r110;
                                            long length5 = bArr.length;
                                            m36Var2.v = r11;
                                            m36Var2.w = bArr;
                                            m36Var2.x = str5;
                                            m36Var2.z = j;
                                            m36Var2.D = 8;
                                            objK = r14.k(length5, m36Var2);
                                            r18 = r11;
                                            r16 = r10;
                                            r15 = r14;
                                            if (objK == r10) {
                                                return r10;
                                            }
                                            m36Var2.v = r18;
                                            m36Var2.w = bArr;
                                            m36Var2.x = str5;
                                            m36Var2.z = j;
                                            m36Var2.D = 9;
                                            if (r15.e(j, m36Var2) == r16) {
                                                return r16;
                                            }
                                            bArr2 = bArr;
                                            r19 = r18;
                                            yi4 yi4Var3 = yi4.a;
                                            r22.getClass();
                                            r22.n(r19, yi4Var3);
                                            int length6 = bArr2.length;
                                            ef8Var.getClass();
                                            return si4.a;
                                        }
                                        return r23;
                                    case 5:
                                        t4a t4aVar6 = (t4a) m36Var2.w;
                                        str3 = (String) m36Var2.v;
                                        d26.N(objJ);
                                        t4aVar4 = t4aVar6;
                                        sc2Var = (sc2) objJ;
                                        if (ez1.D(sc2Var) != 0) {
                                            break;
                                        }
                                        wi4 wi4Var6 = new wi4("Uploading to Google Drive...");
                                        r22.getClass();
                                        r22.n(null, wi4Var6);
                                        g71Var.getClass();
                                        dp1 dp1Var4 = new dp1();
                                        g71.r(sc2Var, dp1Var4);
                                        String str9 = str3;
                                        bArrW = dp1Var4.w(dp1Var4.t);
                                        strG = ez1.G(sc2Var);
                                        ja3 ja3Var4 = null;
                                        t4aVar4.g(null);
                                        ay3 ay3Var4 = xc4.a;
                                        gx3Var = gx3.u;
                                        r21 = "NEEDS_CONSENT";
                                        str = "Backup failed";
                                        r21 = r23;
                                        r110 = r110;
                                        r110 = r20;
                                        iw1Var = new iw1(this, str9, bArrW, ja3Var4, (byte) 8);
                                        r3 = 0;
                                        m36Var2.v = null;
                                        m36Var2.w = bArrW;
                                        m36Var2.x = strG;
                                        m36Var2.D = 6;
                                        if (i53.T(gx3Var, iw1Var, m36Var2) != r21) {
                                            return r21;
                                        }
                                        bArr = bArrW;
                                        str4 = strG;
                                        r3 = r3;
                                        r21 = r21;
                                        r110 = r110;
                                        r110 = r110;
                                        r21 = r21;
                                        gu3 gu3Var24 = gu3.a;
                                        jA7 = gu3.A();
                                        m36Var2.v = r3;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str4;
                                        m36Var2.z = jA7;
                                        m36Var2.D = 7;
                                        if (r110.l(jA7, m36Var2) == r21) {
                                            return r21;
                                        }
                                        str5 = str4;
                                        j = jA7;
                                        r11 = r3;
                                        r10 = r21;
                                        r14 = r110;
                                        long length7 = bArr.length;
                                        m36Var2.v = r11;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str5;
                                        m36Var2.z = j;
                                        m36Var2.D = 8;
                                        objK = r14.k(length7, m36Var2);
                                        r18 = r11;
                                        r16 = r10;
                                        r15 = r14;
                                        if (objK == r10) {
                                            return r10;
                                        }
                                        m36Var2.v = r18;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str5;
                                        m36Var2.z = j;
                                        m36Var2.D = 9;
                                        if (r15.e(j, m36Var2) == r16) {
                                            return r16;
                                        }
                                        bArr2 = bArr;
                                        r19 = r18;
                                        yi4 yi4Var4 = yi4.a;
                                        r22.getClass();
                                        r22.n(r19, yi4Var4);
                                        int length8 = bArr2.length;
                                        ef8Var.getClass();
                                        return si4.a;
                                    case 6:
                                        str4 = m36Var2.x;
                                        byte[] bArr3 = (byte[]) m36Var2.w;
                                        d26.N(objJ);
                                        bArr = bArr3;
                                        r21 = "NEEDS_CONSENT";
                                        str = "Backup failed";
                                        r110 = r110;
                                        r3 = 0;
                                        r21 = r23;
                                        r110 = r20;
                                        gu3 gu3Var25 = gu3.a;
                                        jA7 = gu3.A();
                                        m36Var2.v = r3;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str4;
                                        m36Var2.z = jA7;
                                        m36Var2.D = 7;
                                        if (r110.l(jA7, m36Var2) == r21) {
                                            return r21;
                                        }
                                        str5 = str4;
                                        j = jA7;
                                        r11 = r3;
                                        r10 = r21;
                                        r14 = r110;
                                        long length9 = bArr.length;
                                        m36Var2.v = r11;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str5;
                                        m36Var2.z = j;
                                        m36Var2.D = 8;
                                        objK = r14.k(length9, m36Var2);
                                        r18 = r11;
                                        r16 = r10;
                                        r15 = r14;
                                        if (objK == r10) {
                                            return r10;
                                        }
                                        m36Var2.v = r18;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str5;
                                        m36Var2.z = j;
                                        m36Var2.D = 9;
                                        if (r15.e(j, m36Var2) == r16) {
                                            return r16;
                                        }
                                        bArr2 = bArr;
                                        r19 = r18;
                                        yi4 yi4Var5 = yi4.a;
                                        r22.getClass();
                                        r22.n(r19, yi4Var5);
                                        int length10 = bArr2.length;
                                        ef8Var.getClass();
                                        return si4.a;
                                    case 7:
                                        j = m36Var2.z;
                                        String str10 = m36Var2.x;
                                        bArr = (byte[]) m36Var2.w;
                                        d26.N(objJ);
                                        str5 = str10;
                                        r14 = r110;
                                        r11 = 0;
                                        r10 = r23;
                                        long length11 = bArr.length;
                                        m36Var2.v = r11;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str5;
                                        m36Var2.z = j;
                                        m36Var2.D = 8;
                                        objK = r14.k(length11, m36Var2);
                                        r18 = r11;
                                        r16 = r10;
                                        r15 = r14;
                                        if (objK == r10) {
                                            return r10;
                                        }
                                        m36Var2.v = r18;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str5;
                                        m36Var2.z = j;
                                        m36Var2.D = 9;
                                        if (r15.e(j, m36Var2) == r16) {
                                            return r16;
                                        }
                                        bArr2 = bArr;
                                        r19 = r18;
                                        yi4 yi4Var6 = yi4.a;
                                        r22.getClass();
                                        r22.n(r19, yi4Var6);
                                        int length12 = bArr2.length;
                                        ef8Var.getClass();
                                        return si4.a;
                                    case 8:
                                        j = m36Var2.z;
                                        String str11 = m36Var2.x;
                                        byte[] bArr4 = (byte[]) m36Var2.w;
                                        d26.N(objJ);
                                        str5 = str11;
                                        r15 = r110;
                                        bArr = bArr4;
                                        r16 = r23;
                                        r18 = 0;
                                        m36Var2.v = r18;
                                        m36Var2.w = bArr;
                                        m36Var2.x = str5;
                                        m36Var2.z = j;
                                        m36Var2.D = 9;
                                        if (r15.e(j, m36Var2) == r16) {
                                            return r16;
                                        }
                                        bArr2 = bArr;
                                        r19 = r18;
                                        yi4 yi4Var7 = yi4.a;
                                        r22.getClass();
                                        r22.n(r19, yi4Var7);
                                        int length13 = bArr2.length;
                                        ef8Var.getClass();
                                        return si4.a;
                                    case 9:
                                        bArr2 = (byte[]) m36Var2.w;
                                        d26.N(objJ);
                                        r19 = 0;
                                        yi4 yi4Var8 = yi4.a;
                                        r22.getClass();
                                        r22.n(r19, yi4Var8);
                                        int length14 = bArr2.length;
                                        ef8Var.getClass();
                                        return si4.a;
                                    case 10:
                                        d26.N(objJ);
                                        return r20;
                                    case 11:
                                        zEquals = m36Var2.A;
                                        string = m36Var2.y;
                                        d26.N(objJ);
                                        if (zEquals) {
                                        }
                                    case 12:
                                        iOException = (IOException) m36Var2.w;
                                        d26.N(objJ);
                                        message3 = iOException.getMessage();
                                        if (message3 == null) {
                                            message3 = iOException.getClass().getSimpleName();
                                        }
                                        return new ti4(message3);
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        th = (Throwable) m36Var2.w;
                                        d26.N(objJ);
                                        message4 = th.getMessage();
                                        if (message4 == null) {
                                            message4 = th.getClass().getSimpleName();
                                        }
                                        return new ti4(message4);
                                    default:
                                        ds.r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                }
                            } catch (g46 e14) {
                                e = e14;
                                r3 = 0;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            obj2 = null;
                            r7 = i4;
                        }
                    } catch (CancellationException e15) {
                        e = e15;
                        obj = null;
                    }
                } catch (Throwable th13) {
                    th = th13;
                }
            } catch (g46 e16) {
                e = e16;
                f46Var = e.t;
                if (f46Var != null) {
                    H = r3;
                } else {
                    H = r3;
                }
                if (H == 0) {
                    H = "";
                }
                ?? sb5 = new StringBuilder("HTTP ");
                i = e.q;
                sb5.append(i);
                sb5.append(" ");
                sb5.append(H);
                string = xcg.y1(sb5.toString()).toString();
                leg.X0(ef8Var.a, r3, bjb.p(r23, string), false);
                if (i == 401) {
                    zi4 zi4Var110 = new zi4(r20, true, false);
                    r22.getClass();
                    r22.n(r3, zi4Var110);
                    gu3 gu3Var111 = gu3.a;
                    jA4 = gu3.A();
                    m36Var2.v = r3;
                    m36Var2.w = r3;
                    m36Var2.x = r3;
                    m36Var2.y = r3;
                    m36Var2.D = 10;
                    r17 = r110;
                    if (r110.d(jA4, m36Var2, r21) == r21) {
                        return r21;
                    }
                    return r17;
                }
                zEquals = H.equals("storageQuotaExceeded");
                zi4 zi4Var111 = new zi4(string, true, !zEquals);
                r22.getClass();
                r22.n(r3, zi4Var111);
                gu3 gu3Var112 = gu3.a;
                jA3 = gu3.A();
                if (zEquals) {
                }
                m36Var2.v = r3;
                m36Var2.w = r3;
                m36Var2.x = r3;
                m36Var2.y = string;
                m36Var2.A = zEquals;
                m36Var2.D = 11;
                if (r110.d(jA3, m36Var2, str2) == r21) {
                    return r21;
                }
            } catch (IOException e17) {
                e = e17;
            }
        } catch (IOException e18) {
            iOException = e18;
            r9 = r23;
            r5 = "Drive backup failed: ";
            str = "Backup failed";
            r13 = r110;
            r6 = 0;
            leg.X0(ef8Var.a, r6, r5.concat(iOException.getClass().getSimpleName()), false);
            message2 = iOException.getMessage();
            if (message2 == null) {
                message2 = str;
            }
            zi4 zi4Var112 = new zi4(message2, true, true);
            r22.getClass();
            r22.n(r6, zi4Var112);
            gu3 gu3Var113 = gu3.a;
            jA2 = gu3.A();
            m36Var2.v = r6;
            m36Var2.w = iOException;
            m36Var2.x = r6;
            m36Var2.D = 12;
            if (r13.d(jA2, m36Var2, "TRANSIENT") == r9) {
                return r9;
            }
        } catch (Throwable th14) {
            th = th14;
            r8 = r23;
            str = "Backup failed";
            r12 = r110;
            r4 = 0;
            leg.g0(ef8Var.a, "Drive backup failed", th);
            message = th.getMessage();
            if (message == null) {
                message = str;
            }
            zi4 zi4Var113 = new zi4(message, true, true);
            r22.getClass();
            r22.n(r4, zi4Var113);
            gu3 gu3Var114 = gu3.a;
            jA = gu3.A();
            m36Var2.v = r4;
            m36Var2.w = th;
            m36Var2.x = r4;
            m36Var2.D = 13;
            if (r12.d(jA, m36Var2, "TRANSIENT") == r8) {
                return r8;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[PHI: r12
      0x00b5: PHI (r12v9 java.lang.String) = (r12v8 java.lang.String), (r12v14 java.lang.String) binds: [B:43:0x00b3, B:17:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        if (r14 != r10) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bd, code lost:
    
        if (r7.b(r0) == r10) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.dm0 r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.d(dm0, la3):java.lang.Object");
    }

    public final void e() {
        n5g n5gVar = this.i;
        dj4 dj4Var = (dj4) n5gVar.getValue();
        if ((dj4Var instanceof yi4) || (dj4Var instanceof bj4) || (dj4Var instanceof zi4) || (dj4Var instanceof xi4)) {
            n5gVar.getClass();
            n5gVar.n(null, aj4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (defpackage.i53.T(r1, r6, r0) == r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.p36
            if (r0 == 0) goto L13
            r0 = r9
            p36 r0 = (defpackage.p36) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            p36 r0 = new p36
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r9)     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            goto L7f
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r4
        L31:
            java.lang.String r8 = r0.v
            defpackage.d26.N(r9)
            goto L46
        L37:
            defpackage.d26.N(r9)
            r0.v = r8
            r0.y = r3
            b46 r9 = r7.l
            java.lang.Object r9 = r9.j(r0)
            if (r9 == r5) goto L67
        L46:
            boolean r1 = r9 instanceof defpackage.yj4
            if (r1 == 0) goto L4d
            yj4 r9 = (defpackage.yj4) r9
            goto L4e
        L4d:
            r9 = r4
        L4e:
            if (r9 == 0) goto L86
            java.lang.String r9 = r9.a()
            ay3 r1 = defpackage.xc4.a     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            gx3 r1 = defpackage.gx3.u     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            q36 r6 = new q36     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            r6.<init>(r7, r9, r8, r4)     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            r0.v = r4     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            r0.y = r2     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            java.lang.Object r7 = defpackage.i53.T(r1, r6, r0)     // Catch: java.lang.Exception -> L68 java.util.concurrent.CancellationException -> L84
            if (r7 != r5) goto L7f
        L67:
            return r5
        L68:
            r7 = move-exception
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getSimpleName()
            java.lang.String r8 = "Drive backup delete failed: "
            java.lang.String r7 = r8.concat(r7)
            ef8 r8 = defpackage.c46.n
            java.lang.String r8 = r8.a
            r3 = 0
            defpackage.leg.X0(r8, r4, r7, r3)
        L7f:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            return r7
        L84:
            r7 = move-exception
            throw r7
        L86:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.f(java.lang.String, la3):java.lang.Object");
    }

    public final void g() {
        i53.A(this.c, null, null, new l36(this, null, (byte) 1), 3);
    }

    public final void h() {
        ay3 ay3Var = xc4.a;
        i53.A(this.c, gx3.u, null, new cr(this, null, (byte) 12), 2);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[Catch: Exception -> 0x008b, CancellationException -> 0x008d, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x008d, Exception -> 0x008b, blocks: (B:14:0x002f, B:32:0x007f, B:34:0x0087), top: B:53:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object i(String str, Uri uri, la3 la3Var) {
        r36 r36Var;
        Uri uri2;
        String str2;
        Uri uri3;
        boolean zBooleanValue;
        if (la3Var instanceof r36) {
            r36Var = (r36) la3Var;
            int i = r36Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                r36Var.z = i - Integer.MIN_VALUE;
            } else {
                r36Var = new r36(this, la3Var);
            }
        } else {
            r36Var = new r36(this, la3Var);
        }
        r36 r36Var2 = r36Var;
        Object objT = r36Var2.x;
        int i2 = r36Var2.z;
        d2 d2Var = this.k;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objT);
            r36Var2.v = str;
            r36Var2.w = uri;
            r36Var2.z = 1;
            Object objJ = this.l.j(r36Var2);
            if (objJ != jc3Var) {
                uri2 = uri;
                objT = objJ;
                str2 = str;
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uri3 = r36Var2.w;
            try {
                d26.N(objT);
                zBooleanValue = ((Boolean) objT).booleanValue();
                if (!zBooleanValue) {
                    d2Var.j(uri3);
                }
            } catch (CancellationException e) {
                e = e;
                d2Var.j(uri3);
                throw e;
            } catch (Exception e2) {
                e = e2;
                leg.X0(n.a, null, "Drive backup download failed: ".concat(e.getClass().getSimpleName()), false);
                d2Var.j(uri3);
                zBooleanValue = false;
            }
            return Boolean.valueOf(zBooleanValue);
        }
        Uri uri4 = r36Var2.w;
        str2 = r36Var2.v;
        d26.N(objT);
        uri2 = uri4;
        yj4 yj4Var = objT instanceof yj4 ? (yj4) objT : null;
        if (yj4Var == null) {
            return Boolean.FALSE;
        }
        String strA = yj4Var.a();
        try {
            ay3 ay3Var = xc4.a;
            gx3 gx3Var = gx3.u;
            xh xhVar = new xh(this, strA, str2, uri2, null, (byte) 9);
            r36Var2.v = null;
            r36Var2.w = uri2;
            r36Var2.z = 2;
            objT = i53.T(gx3Var, xhVar, r36Var2);
            if (objT != jc3Var) {
                uri3 = uri2;
                zBooleanValue = ((Boolean) objT).booleanValue();
                if (!zBooleanValue) {
                    d2Var.j(uri3);
                }
                return Boolean.valueOf(zBooleanValue);
            }
            return jc3Var;
        } catch (CancellationException e3) {
            e = e3;
            uri3 = uri2;
            d2Var.j(uri3);
            throw e;
        } catch (Exception e4) {
            e = e4;
            uri3 = uri2;
            leg.X0(n.a, null, "Drive backup download failed: ".concat(e.getClass().getSimpleName()), false);
            d2Var.j(uri3);
            zBooleanValue = false;
        }
    }

    public final void j(gt5 gt5Var) {
        ay3 ay3Var = xc4.a;
        i53.A(this.c, gx3.u, null, new xg3((byte) 19, null, this, gt5Var), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(la3 la3Var) {
        s36 s36Var;
        if (la3Var instanceof s36) {
            s36Var = (s36) la3Var;
            int i = s36Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                s36Var.x = i - Integer.MIN_VALUE;
            } else {
                s36Var = new s36(this, la3Var);
            }
        } else {
            s36Var = new s36(this, la3Var);
        }
        Object objJ = s36Var.v;
        int i2 = s36Var.x;
        if (i2 == 0) {
            d26.N(objJ);
            s36Var.x = 1;
            objJ = this.l.j(s36Var);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objJ);
        }
        yj4 yj4Var = objJ instanceof yj4 ? (yj4) objJ : null;
        if (yj4Var != null) {
            return yj4Var.a();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(Intent intent, la3 la3Var) {
        t36 t36Var;
        if (la3Var instanceof t36) {
            t36Var = (t36) la3Var;
            int i = t36Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                t36Var.x = i - Integer.MIN_VALUE;
            } else {
                t36Var = new t36(this, la3Var);
            }
        } else {
            t36Var = new t36(this, la3Var);
        }
        Object objD = t36Var.v;
        int i2 = t36Var.x;
        boolean zBooleanValue = false;
        ef8 ef8Var = n;
        try {
            if (i2 == 0) {
                d26.N(objD);
                if (intent == null) {
                    leg.X0(ef8Var.a, null, "Drive authorization cancelled by user", false);
                    return Boolean.FALSE;
                }
                dr4.E(this.b);
                dm0 dm0VarD = gjk.d(intent);
                t36Var.x = 1;
                objD = d(dm0VarD, t36Var);
                Object obj = jc3.q;
                if (objD == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objD);
            }
            zBooleanValue = ((Boolean) objD).booleanValue();
        } catch (h60 e) {
            int i3 = e.q.q;
            if (i3 == 16) {
                leg.X0(ef8Var.a, null, tb2.k(i3, "Drive authorization cancelled (", ")"), false);
            } else {
                leg.g0(ef8Var.a, bjb.C(i3, "Drive authorization failed: "), e);
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(la3 la3Var) {
        u36 u36Var;
        if (la3Var instanceof u36) {
            u36Var = (u36) la3Var;
            int i = u36Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                u36Var.x = i - Integer.MIN_VALUE;
            } else {
                u36Var = new u36(this, la3Var);
            }
        } else {
            u36Var = new u36(this, la3Var);
        }
        Object objV = u36Var.v;
        int i2 = u36Var.x;
        if (i2 == 0) {
            d26.N(objV);
            nj njVar = this.f.n;
            u36Var.x = 1;
            objV = bf3.v(njVar, u36Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        CharSequence charSequence = (CharSequence) objV;
        return Boolean.valueOf(!(charSequence == null || xcg.X0(charSequence)));
    }

    public final boolean n() {
        n5g n5gVar = this.i;
        return (n5gVar.getValue() instanceof wi4) || (n5gVar.getValue() instanceof cj4);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[Catch: Exception -> 0x0093, g46 -> 0x00a8, CancellationException -> 0x00c6, TRY_ENTER, TryCatch #2 {g46 -> 0x00a8, CancellationException -> 0x00c6, Exception -> 0x0093, blocks: (B:20:0x0044, B:36:0x008b, B:34:0x0076), top: B:60:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        if (r13 != r11) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        if (r13 != r11) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.o(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(la3 la3Var) {
        w36 w36Var;
        if (la3Var instanceof w36) {
            w36Var = (w36) la3Var;
            int i = w36Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w36Var.x = i - Integer.MIN_VALUE;
            } else {
                w36Var = new w36(this, la3Var);
            }
        } else {
            w36Var = new w36(this, la3Var);
        }
        Object obj = w36Var.v;
        int i2 = w36Var.x;
        if (i2 == 0) {
            d26.N(obj);
            gu3 gu3Var = gu3.a;
            long jA = gu3.A();
            w36Var.x = 1;
            Object objD = this.f.d(jA, w36Var, "NEEDS_CONSENT");
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return oj4.a;
    }

    public final void q() {
        if (n() || this.d.i.b()) {
            return;
        }
        ay3 ay3Var = xc4.a;
        i53.A(this.c, gx3.u, null, new x36(this, null, (byte) 0), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(la3 la3Var) {
        y36 y36Var;
        if (la3Var instanceof y36) {
            y36Var = (y36) la3Var;
            int i = y36Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                y36Var.x = i - Integer.MIN_VALUE;
            } else {
                y36Var = new y36(this, la3Var);
            }
        } else {
            y36Var = new y36(this, la3Var);
        }
        Object objC = y36Var.v;
        int i2 = y36Var.x;
        v4a v4aVar = this.m;
        try {
            if (i2 == 0) {
                d26.N(objC);
                if (!v4aVar.f()) {
                    return ri4.a;
                }
                y36Var.x = 1;
                objC = c(y36Var);
                Object obj = jc3.q;
                if (objC == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objC);
            }
            v4aVar.g(null);
            return objC;
        } catch (Throwable th) {
            v4aVar.g(null);
            throw th;
        }
    }

    public final void s(boolean z) {
        u(null, z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        if (r8 == r5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.z36
            if (r0 == 0) goto L13
            r0 = r8
            z36 r0 = (defpackage.z36) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            z36 r0 = new z36
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            ii4 r2 = defpackage.ii4.a
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2c
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            goto L84
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L33:
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            goto L60
        L37:
            defpackage.d26.N(r8)
            android.content.Context r8 = r7.b     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            gjk r8 = defpackage.dr4.E(r8)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            cm0 r1 = com.google.android.gms.auth.api.identity.AuthorizationRequest.d()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            com.google.android.gms.common.api.Scope r6 = defpackage.c46.o     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            java.util.List r6 = defpackage.bn1.N(r6)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            r1.c(r6)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            com.google.android.gms.auth.api.identity.AuthorizationRequest r1 = r1.a()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            nfl r8 = r8.c(r1)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            r8.getClass()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            r0.x = r4     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            java.lang.Object r8 = defpackage.v7h.K(r8, r0)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            if (r8 == r5) goto L83
        L60:
            dm0 r8 = (defpackage.dm0) r8     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            android.app.PendingIntent r1 = r8.f()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            boolean r4 = r8.i()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            if (r4 == 0) goto L7b
            if (r1 == 0) goto L7b
            ki4 r7 = new ki4     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            android.content.IntentSender r8 = r1.getIntentSender()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            r8.getClass()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            r7.<init>(r8)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            return r7
        L7b:
            r0.x = r3     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            java.lang.Object r8 = r7.d(r8, r0)     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            if (r8 != r5) goto L84
        L83:
            return r5
        L84:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            boolean r7 = r8.booleanValue()     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            if (r7 == 0) goto L8f
            ji4 r7 = defpackage.ji4.a     // Catch: java.lang.Exception -> L90 java.util.concurrent.CancellationException -> L9b
            return r7
        L8f:
            return r2
        L90:
            r7 = move-exception
            java.lang.String r8 = "Drive authorization request failed"
            ef8 r0 = defpackage.c46.n
            java.lang.String r0 = r0.a
            defpackage.leg.g0(r0, r8, r7)
            return r2
        L9b:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c46.t(la3):java.lang.Object");
    }

    public final boolean u(String str, boolean z) {
        if (n() || this.d.i.b()) {
            return false;
        }
        cj4 cj4Var = new cj4();
        n5g n5gVar = this.i;
        n5gVar.getClass();
        n5gVar.n(null, cj4Var);
        ay3 ay3Var = xc4.a;
        i53.A(this.c, gx3.u, null, new lb1(this, z, str, (ja3) null), 2);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[PHI: r3 r12
      0x00b5: PHI (r3v5 boolean) = (r3v4 boolean), (r3v6 boolean) binds: [B:28:0x009c, B:34:0x00b4] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r12v3 sc2) = (r12v2 sc2), (r12v4 sc2) binds: [B:28:0x009c, B:34:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:44:0x0107  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00d9, please report this as an issue */
    public final Object v(byte[] bArr, boolean z, la3 la3Var) throws Throwable {
        a46 a46Var;
        boolean z2;
        sc2 sc2Var;
        sc2 sc2Var2;
        Object objB;
        sc2 sc2Var3;
        sc2 sc2Var4;
        if (la3Var instanceof a46) {
            a46Var = (a46) la3Var;
            int i = a46Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                a46Var.A = i - Integer.MIN_VALUE;
            } else {
                a46Var = new a46(this, la3Var);
            }
        } else {
            a46Var = new a46(this, la3Var);
        }
        Object objG = a46Var.y;
        int i2 = a46Var.A;
        Context context = this.b;
        woi woiVar = woi.a;
        wv0 wv0Var = this.a;
        g71 g71Var = this.d;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objG);
            i36 i36Var = new i36(bArr, (byte) 0);
            g71Var.getClass();
            sc2 sc2VarD = g71.d(i36Var, wv0Var);
            a46Var.v = sc2VarD;
            z2 = z;
            a46Var.x = z2;
            a46Var.A = 1;
            Object objA = g71Var.i.a(new a71(g71Var, sc2VarD, null), a46Var);
            if (objA != jc3Var) {
                objA = woiVar;
            }
            if (objA != jc3Var) {
                sc2Var = sc2VarD;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            z2 = a46Var.x;
            sc2Var = a46Var.v;
            d26.N(objG);
        } else {
            if (i2 == 2) {
                z2 = a46Var.x;
                sc2Var2 = a46Var.v;
                d26.N(objG);
                if (z2) {
                    if (wv0Var != sc2Var2.b()) {
                        wv0 wv0VarB = sc2Var2.b();
                        a46Var.v = sc2Var2;
                        a46Var.w = wv0Var;
                        a46Var.x = z2;
                        a46Var.A = 4;
                        objG = this.g.g(wv0VarB, a46Var);
                        if (objG != jc3Var) {
                            sc2Var4 = sc2Var2;
                        }
                    } else {
                        ef8 ef8Var = SyncWorker.i;
                        uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                    }
                    return woiVar;
                }
                tfe tfeVarD = sc2Var2.d();
                a46Var.v = sc2Var2;
                a46Var.x = z2;
                a46Var.A = 3;
                objB = g71Var.f.b(tfeVarD, a46Var);
                if (objB != jc3Var) {
                    objB = woiVar;
                }
                if (objB != jc3Var) {
                    sc2Var3 = sc2Var2;
                    sc2Var2 = sc2Var3;
                    if (wv0Var != sc2Var2.b()) {
                        wv0 wv0VarB2 = sc2Var2.b();
                        a46Var.v = sc2Var2;
                        a46Var.w = wv0Var;
                        a46Var.x = z2;
                        a46Var.A = 4;
                        objG = this.g.g(wv0VarB2, a46Var);
                        if (objG != jc3Var) {
                            sc2Var4 = sc2Var2;
                        }
                    } else {
                        ef8 ef8Var2 = SyncWorker.i;
                        uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                    }
                    return woiVar;
                }
                return jc3Var;
            }
            if (i2 == 3) {
                z2 = a46Var.x;
                sc2Var3 = a46Var.v;
                d26.N(objG);
                sc2Var2 = sc2Var3;
                if (wv0Var != sc2Var2.b()) {
                    wv0 wv0VarB3 = sc2Var2.b();
                    a46Var.v = sc2Var2;
                    a46Var.w = wv0Var;
                    a46Var.x = z2;
                    a46Var.A = 4;
                    objG = this.g.g(wv0VarB3, a46Var);
                    if (objG != jc3Var) {
                        sc2Var4 = sc2Var2;
                    }
                    return jc3Var;
                }
                ef8 ef8Var3 = SyncWorker.i;
                uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                return woiVar;
            }
            if (i2 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wv0Var = a46Var.w;
            sc2Var4 = a46Var.v;
            d26.N(objG);
        }
        if (!((Boolean) objG).booleanValue()) {
            leg.X0(n.a, null, "Restore: setActive(" + sc2Var4.b() + ") refused; staying on " + wv0Var + ". Refresh sync scheduled.", false);
            ef8 ef8Var4 = SyncWorker.i;
            uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
        }
        return woiVar;
        yb8 yb8VarC = sc2Var.c();
        a46Var.v = sc2Var;
        a46Var.x = z2;
        a46Var.A = 2;
        if (g71Var.o(yb8VarC, a46Var) != jc3Var) {
            sc2Var2 = sc2Var;
            if (z2) {
                if (wv0Var != sc2Var2.b()) {
                    wv0 wv0VarB4 = sc2Var2.b();
                    a46Var.v = sc2Var2;
                    a46Var.w = wv0Var;
                    a46Var.x = z2;
                    a46Var.A = 4;
                    objG = this.g.g(wv0VarB4, a46Var);
                    if (objG != jc3Var) {
                        sc2Var4 = sc2Var2;
                        if (!((Boolean) objG).booleanValue()) {
                            leg.X0(n.a, null, "Restore: setActive(" + sc2Var4.b() + ") refused; staying on " + wv0Var + ". Refresh sync scheduled.", false);
                            ef8 ef8Var5 = SyncWorker.i;
                            uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                        }
                    }
                } else {
                    ef8 ef8Var6 = SyncWorker.i;
                    uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                }
                return woiVar;
            }
            tfe tfeVarD2 = sc2Var2.d();
            a46Var.v = sc2Var2;
            a46Var.x = z2;
            a46Var.A = 3;
            objB = g71Var.f.b(tfeVarD2, a46Var);
            if (objB != jc3Var) {
                objB = woiVar;
            }
            if (objB != jc3Var) {
                sc2Var3 = sc2Var2;
                sc2Var2 = sc2Var3;
                if (wv0Var != sc2Var2.b()) {
                    wv0 wv0VarB5 = sc2Var2.b();
                    a46Var.v = sc2Var2;
                    a46Var.w = wv0Var;
                    a46Var.x = z2;
                    a46Var.A = 4;
                    objG = this.g.g(wv0VarB5, a46Var);
                    if (objG != jc3Var) {
                        sc2Var4 = sc2Var2;
                        if (!((Boolean) objG).booleanValue()) {
                            leg.X0(n.a, null, "Restore: setActive(" + sc2Var4.b() + ") refused; staying on " + wv0Var + ". Refresh sync scheduled.", false);
                            ef8 ef8Var7 = SyncWorker.i;
                            uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                        }
                    }
                } else {
                    ef8 ef8Var8 = SyncWorker.i;
                    uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                }
                return woiVar;
            }
        }
        return jc3Var;
    }
}
