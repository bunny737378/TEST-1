package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class yz1 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ yz1[] $VALUES;
    public static final xz1 Companion;
    public static final yz1 FADE;
    public static final yz1 SLIDE;

    static {
        yz1 yz1Var = new yz1("FADE", 0);
        FADE = yz1Var;
        yz1 yz1Var2 = new yz1("SLIDE", 1);
        SLIDE = yz1Var2;
        yz1[] yz1VarArr = {yz1Var, yz1Var2};
        $VALUES = yz1VarArr;
        $ENTRIES = new ws4(yz1VarArr);
        Companion = new xz1();
    }

    public static yz1 valueOf(String str) {
        return (yz1) Enum.valueOf(yz1.class, str);
    }

    public static yz1[] values() {
        return (yz1[]) $VALUES.clone();
    }
}
