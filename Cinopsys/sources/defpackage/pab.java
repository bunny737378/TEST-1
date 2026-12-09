package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class pab {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ pab[] $VALUES;
    public static final oab Companion;
    public static final pab FADE;
    public static final pab FADE_AND_SCALE;
    public static final pab SCALE;
    public static final pab SLIDE;

    static {
        pab pabVar = new pab("FADE", 0);
        FADE = pabVar;
        pab pabVar2 = new pab("FADE_AND_SCALE", 1);
        FADE_AND_SCALE = pabVar2;
        pab pabVar3 = new pab("SCALE", 2);
        SCALE = pabVar3;
        pab pabVar4 = new pab("SLIDE", 3);
        SLIDE = pabVar4;
        pab[] pabVarArr = {pabVar, pabVar2, pabVar3, pabVar4};
        $VALUES = pabVarArr;
        $ENTRIES = new ws4(pabVarArr);
        Companion = new oab();
    }

    public static pab valueOf(String str) {
        return (pab) Enum.valueOf(pab.class, str);
    }

    public static pab[] values() {
        return (pab[]) $VALUES.clone();
    }
}
