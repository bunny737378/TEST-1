package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class m8b {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ m8b[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final m8b BUTTON;
    public static final m8b CAROUSEL;
    public static final l8b Companion;
    public static final m8b PACKAGE;
    public static final m8b PACKAGE_SELECTION_SHEET;
    public static final m8b PURCHASE_BUTTON;
    public static final m8b SWITCH;
    public static final m8b TAB;
    public static final m8b TEXT;

    static {
        m8b m8bVar = new m8b("TAB", 0);
        TAB = m8bVar;
        m8b m8bVar2 = new m8b("SWITCH", 1);
        SWITCH = m8bVar2;
        m8b m8bVar3 = new m8b("CAROUSEL", 2);
        CAROUSEL = m8bVar3;
        m8b m8bVar4 = new m8b("BUTTON", 3);
        BUTTON = m8bVar4;
        m8b m8bVar5 = new m8b("TEXT", 4);
        TEXT = m8bVar5;
        m8b m8bVar6 = new m8b("PACKAGE", 5);
        PACKAGE = m8bVar6;
        m8b m8bVar7 = new m8b("PACKAGE_SELECTION_SHEET", 6);
        PACKAGE_SELECTION_SHEET = m8bVar7;
        m8b m8bVar8 = new m8b("PURCHASE_BUTTON", 7);
        PURCHASE_BUTTON = m8bVar8;
        m8b[] m8bVarArr = {m8bVar, m8bVar2, m8bVar3, m8bVar4, m8bVar5, m8bVar6, m8bVar7, m8bVar8};
        $VALUES = m8bVarArr;
        $ENTRIES = new ws4(m8bVarArr);
        Companion = new l8b();
        $cachedSerializer$delegate = e77.H(ip7.t, new gq9((byte) 17));
    }

    public static m8b valueOf(String str) {
        return (m8b) Enum.valueOf(m8b.class, str);
    }

    public static m8b[] values() {
        return (m8b[]) $VALUES.clone();
    }
}
