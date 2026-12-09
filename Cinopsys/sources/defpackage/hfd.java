package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hfd {
    public static final zk4 a = new zk4(new noc((byte) 23), (byte) 0);
    public static final long b = qt.D(8);

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public static final void a(defpackage.gfd r29, defpackage.cz2 r30, defpackage.uu5 r31, int r32) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hfd.a(gfd, cz2, uu5, int):void");
    }

    public static final gfd b(ued uedVar, uu5 uu5Var) {
        uedVar.getClass();
        return (gfd) uu5Var.k(a);
    }

    public static final gfd c(gfd gfdVar) {
        gfdVar.getClass();
        e6h e6hVar = gfdVar.a;
        e6h e6hVar2 = new e6h(e6hVar != null ? e6hVar.a : b);
        qj3 qj3Var = gfdVar.b;
        if (qj3Var == null) {
            qj3Var = dok.D0;
        }
        qj3 qj3Var2 = qj3Var;
        u58 u58Var = gfdVar.c;
        if (u58Var == null) {
            u58Var = u58.f;
        }
        fw4 fw4Var = vp5.d;
        e6h e6hVar3 = u58Var.a;
        e6h e6hVar4 = new e6h(e6hVar3 != null ? e6hVar3.a : vp5.a);
        e6h e6hVar5 = u58Var.b;
        e6h e6hVar6 = new e6h(e6hVar5 != null ? e6hVar5.a : vp5.b);
        e6h e6hVar7 = u58Var.c;
        e6h e6hVar8 = new e6h(e6hVar7 != null ? e6hVar7.a : vp5.c);
        fw4 fw4Var2 = u58Var.d;
        if (fw4Var2 == null) {
            fw4Var2 = vp5.d;
        }
        fw4 fw4Var3 = u58Var.e;
        if (fw4Var3 == null) {
            fw4Var3 = vp5.e;
        }
        u58 u58Var2 = new u58(e6hVar4, e6hVar6, e6hVar8, fw4Var2, fw4Var3);
        fj1 fj1Var = gfdVar.d;
        if (fj1Var == null) {
            fj1Var = ij1.a;
        }
        fj1 fj1Var2 = fj1Var;
        bj2 bj2Var = gfdVar.e;
        if (bj2Var == null) {
            bj2Var = bj2.e;
        }
        t5h t5hVar = aj2.a;
        bj2 bj2Var2 = bj2Var;
        t5h t5hVar2 = bj2Var2.a;
        if (t5hVar2 == null) {
            t5hVar2 = aj2.a;
        }
        sr9 sr9Var = bj2Var2.b;
        if (sr9Var == null) {
            sr9Var = aj2.c;
        }
        e6h e6hVar9 = bj2Var2.c;
        e6h e6hVar10 = new e6h(e6hVar9 != null ? e6hVar9.a : aj2.d);
        Boolean bool = bj2Var2.d;
        bj2 bj2Var3 = new bj2(t5hVar2, sr9Var, e6hVar10, Boolean.valueOf(bool != null ? bool.booleanValue() : true));
        zwg zwgVar = gfdVar.f;
        if (zwgVar == null) {
            zwgVar = zwg.e;
        }
        t5h t5hVar3 = vwg.a;
        zwg zwgVar2 = zwgVar;
        t5h t5hVar4 = zwgVar2.a;
        if (t5hVar4 == null) {
            t5hVar4 = vwg.a;
        }
        e6h e6hVar11 = zwgVar2.b;
        e6h e6hVar12 = new e6h(e6hVar11 != null ? e6hVar11.a : vwg.b);
        wl2 wl2Var = zwgVar2.c;
        wl2 wl2Var2 = new wl2(wl2Var != null ? wl2Var.a : vwg.c);
        Float f = zwgVar2.d;
        zwg zwgVar3 = new zwg(t5hVar4, e6hVar12, wl2Var2, Float.valueOf(f != null ? f.floatValue() : 1.0f));
        r07 r07Var = gfdVar.g;
        if (r07Var == null) {
            r07Var = r07.d;
        }
        s1b s1bVar = q07.a;
        r07 r07Var2 = r07Var;
        s1b s1bVar2 = r07Var2.a;
        if (s1bVar2 == null) {
            s1bVar2 = q07.a;
        }
        np6 np6Var = r07Var2.b;
        if (np6Var == null) {
            np6Var = q07.b;
        }
        np6 np6Var2 = r07Var2.c;
        if (np6Var2 == null) {
            np6Var2 = q07.c;
        }
        r07 r07Var3 = new r07(s1bVar2, np6Var, np6Var2);
        ffd ffdVar = gfdVar.h;
        if (ffdVar == null) {
            ffdVar = ffd.i;
        }
        return new gfd(e6hVar2, qj3Var2, u58Var2, fj1Var2, bj2Var3, zwgVar3, r07Var3, ffdVar.a());
    }
}
