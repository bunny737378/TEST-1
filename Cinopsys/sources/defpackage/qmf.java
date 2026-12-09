package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class qmf {
    public static final qmf q;
    public static final qmf t;
    public static final qmf u;
    public static final /* synthetic */ qmf[] v;

    static {
        qmf qmfVar = new qmf("VERIFIED", 0);
        q = qmfVar;
        qmf qmfVar2 = new qmf("REJECTED", 1);
        t = qmfVar2;
        qmf qmfVar3 = new qmf("INDETERMINATE", 2);
        u = qmfVar3;
        v = new qmf[]{qmfVar, qmfVar2, qmfVar3};
    }

    public static qmf valueOf(String str) {
        return (qmf) Enum.valueOf(qmf.class, str);
    }

    public static qmf[] values() {
        return (qmf[]) v.clone();
    }
}
