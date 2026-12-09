package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class xji {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ xji[] $VALUES;
    public static final xji BOTTOM;
    public static final xji BOTTOM_LEADING;
    public static final xji BOTTOM_TRAILING;
    public static final xji CENTER;
    public static final wji Companion;
    public static final xji LEADING;
    public static final xji TOP;
    public static final xji TOP_LEADING;
    public static final xji TOP_TRAILING;
    public static final xji TRAILING;

    static {
        xji xjiVar = new xji("CENTER", 0);
        CENTER = xjiVar;
        xji xjiVar2 = new xji("LEADING", 1);
        LEADING = xjiVar2;
        xji xjiVar3 = new xji("TRAILING", 2);
        TRAILING = xjiVar3;
        xji xjiVar4 = new xji("TOP", 3);
        TOP = xjiVar4;
        xji xjiVar5 = new xji("BOTTOM", 4);
        BOTTOM = xjiVar5;
        xji xjiVar6 = new xji("TOP_LEADING", 5);
        TOP_LEADING = xjiVar6;
        xji xjiVar7 = new xji("TOP_TRAILING", 6);
        TOP_TRAILING = xjiVar7;
        xji xjiVar8 = new xji("BOTTOM_LEADING", 7);
        BOTTOM_LEADING = xjiVar8;
        xji xjiVar9 = new xji("BOTTOM_TRAILING", 8);
        BOTTOM_TRAILING = xjiVar9;
        xji[] xjiVarArr = {xjiVar, xjiVar2, xjiVar3, xjiVar4, xjiVar5, xjiVar6, xjiVar7, xjiVar8, xjiVar9};
        $VALUES = xjiVarArr;
        $ENTRIES = new ws4(xjiVarArr);
        Companion = new wji();
    }

    public static xji valueOf(String str) {
        return (xji) Enum.valueOf(xji.class, str);
    }

    public static xji[] values() {
        return (xji[]) $VALUES.clone();
    }
}
