package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    public static final d AMAZON;
    public static final d GALAXY;
    public static final d GOOGLE;
    public static final d LEGACY;
    public static final d OTHER_PLATFORM;
    public static final d TEST;

    static {
        d dVar = new d("GOOGLE", 0);
        GOOGLE = dVar;
        d dVar2 = new d("AMAZON", 1);
        AMAZON = dVar2;
        d dVar3 = new d("GALAXY", 2);
        GALAXY = dVar3;
        d dVar4 = new d("LEGACY", 3);
        LEGACY = dVar4;
        d dVar5 = new d("TEST", 4);
        TEST = dVar5;
        d dVar6 = new d("OTHER_PLATFORM", 5);
        OTHER_PLATFORM = dVar6;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
        $VALUES = dVarArr;
        $ENTRIES = new ws4(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
