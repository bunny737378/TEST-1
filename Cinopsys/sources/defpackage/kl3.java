package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class kl3 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ kl3[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final jl3 Companion;
    public static final kl3 FULL_SCREEN;

    static {
        kl3 kl3Var = new kl3("FULL_SCREEN", 0);
        FULL_SCREEN = kl3Var;
        kl3[] kl3VarArr = {kl3Var};
        $VALUES = kl3VarArr;
        $ENTRIES = new ws4(kl3VarArr);
        Companion = new jl3();
        $cachedSerializer$delegate = e77.H(ip7.t, new k23((byte) 15));
    }

    public static kl3 valueOf(String str) {
        return (kl3) Enum.valueOf(kl3.class, str);
    }

    public static kl3[] values() {
        return (kl3[]) $VALUES.clone();
    }
}
