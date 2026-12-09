package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class cf8 {
    public static final /* synthetic */ cf8[] q = {new cf8("Verbose", 0), new cf8("Debug", 1), new cf8("Info", 2), new cf8("Warn", 3), new cf8("Error", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    cf8 EF5;

    public static cf8 valueOf(String str) {
        return (cf8) Enum.valueOf(cf8.class, str);
    }

    public static cf8[] values() {
        return (cf8[]) q.clone();
    }
}
