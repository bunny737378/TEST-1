package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class xxf {
    public static final xxf q;
    public static final xxf t;
    public static final xxf u;
    public static final /* synthetic */ xxf[] v;

    static {
        xxf xxfVar = new xxf("Short", 0);
        q = xxfVar;
        xxf xxfVar2 = new xxf("Long", 1);
        t = xxfVar2;
        xxf xxfVar3 = new xxf("Indefinite", 2);
        u = xxfVar3;
        v = new xxf[]{xxfVar, xxfVar2, xxfVar3};
    }

    public static xxf valueOf(String str) {
        return (xxf) Enum.valueOf(xxf.class, str);
    }

    public static xxf[] values() {
        return (xxf[]) v.clone();
    }
}
