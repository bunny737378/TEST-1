package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class cmb {
    public static final cmb q;
    public static final cmb t;
    public static final cmb u;
    public static final /* synthetic */ cmb[] v;

    static {
        cmb cmbVar = new cmb("Initial", 0);
        q = cmbVar;
        cmb cmbVar2 = new cmb("Main", 1);
        t = cmbVar2;
        cmb cmbVar3 = new cmb("Final", 2);
        u = cmbVar3;
        v = new cmb[]{cmbVar, cmbVar2, cmbVar3};
    }

    public static cmb valueOf(String str) {
        return (cmb) Enum.valueOf(cmb.class, str);
    }

    public static cmb[] values() {
        return (cmb[]) v.clone();
    }
}
