package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cqa extends jra {
    public static final cqa c = new cqa(0, 2, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        x47 x47Var = (x47) hj2Var.c(1);
        int i = x47Var != null ? x47Var.a : 0;
        o32 o32Var = (o32) hj2Var.c(0);
        if (i > 0) {
            dd0Var = new d85(dd0Var, i);
        }
        o32Var.l0(dd0Var, cvfVar, htaVar, kraVar != null ? new oj8(kraVar, cvfVar, (byte) 20) : null);
    }
}
