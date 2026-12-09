package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class emf {
    public static final emf q;
    public static final emf t;
    public static final emf u;
    public static final /* synthetic */ emf[] v;

    static {
        emf emfVar = new emf("OFF", 0);
        q = emfVar;
        emf emfVar2 = new emf("ADDITIVE", 1);
        t = emfVar2;
        emf emfVar3 = new emf("AUTHORITATIVE", 2);
        u = emfVar3;
        v = new emf[]{emfVar, emfVar2, emfVar3};
    }

    public static emf valueOf(String str) {
        return (emf) Enum.valueOf(emf.class, str);
    }

    public static emf[] values() {
        return (emf[]) v.clone();
    }
}
