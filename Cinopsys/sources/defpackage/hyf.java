package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class hyf {
    public static final hyf q;
    public static final hyf t;
    public static final /* synthetic */ hyf[] u;

    static {
        hyf hyfVar = new hyf("Dismissed", 0);
        q = hyfVar;
        hyf hyfVar2 = new hyf("ActionPerformed", 1);
        t = hyfVar2;
        u = new hyf[]{hyfVar, hyfVar2};
    }

    public static hyf valueOf(String str) {
        return (hyf) Enum.valueOf(hyf.class, str);
    }

    public static hyf[] values() {
        return (hyf[]) u.clone();
    }
}
