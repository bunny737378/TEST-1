package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class kca {
    public static final kca q;
    public static final kca t;
    public static final /* synthetic */ kca[] u;

    static {
        kca kcaVar = new kca("Width", 0);
        q = kcaVar;
        kca kcaVar2 = new kca("Height", 1);
        t = kcaVar2;
        u = new kca[]{kcaVar, kcaVar2};
    }

    public static kca valueOf(String str) {
        return (kca) Enum.valueOf(kca.class, str);
    }

    public static kca[] values() {
        return (kca[]) u.clone();
    }
}
