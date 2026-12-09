package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e AMAZON_KEY_GALAXY_STORE;
    public static final e AMAZON_KEY_GOOGLE_STORE;
    public static final e GALAXY_KEY_AMAZON_STORE;
    public static final e GALAXY_KEY_GOOGLE_STORE;
    public static final e GOOGLE_KEY_AMAZON_STORE;
    public static final e GOOGLE_KEY_GALAXY_STORE;
    public static final e LEGACY;
    public static final e OTHER_PLATFORM;
    public static final e SIMULATED_STORE;
    public static final e VALID;

    static {
        e eVar = new e("VALID", 0);
        VALID = eVar;
        e eVar2 = new e("GOOGLE_KEY_AMAZON_STORE", 1);
        GOOGLE_KEY_AMAZON_STORE = eVar2;
        e eVar3 = new e("GOOGLE_KEY_GALAXY_STORE", 2);
        GOOGLE_KEY_GALAXY_STORE = eVar3;
        e eVar4 = new e("AMAZON_KEY_GOOGLE_STORE", 3);
        AMAZON_KEY_GOOGLE_STORE = eVar4;
        e eVar5 = new e("AMAZON_KEY_GALAXY_STORE", 4);
        AMAZON_KEY_GALAXY_STORE = eVar5;
        e eVar6 = new e("GALAXY_KEY_GOOGLE_STORE", 5);
        GALAXY_KEY_GOOGLE_STORE = eVar6;
        e eVar7 = new e("GALAXY_KEY_AMAZON_STORE", 6);
        GALAXY_KEY_AMAZON_STORE = eVar7;
        e eVar8 = new e("LEGACY", 7);
        LEGACY = eVar8;
        e eVar9 = new e("SIMULATED_STORE", 8);
        SIMULATED_STORE = eVar9;
        e eVar10 = new e("OTHER_PLATFORM", 9);
        OTHER_PLATFORM = eVar10;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10};
        $VALUES = eVarArr;
        $ENTRIES = new ws4(eVarArr);
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
