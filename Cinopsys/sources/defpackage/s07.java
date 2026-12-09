package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class s07 {
    public static final /* synthetic */ s07[] q = {new s07("Primary", 0), new s07("Secondary", 1), new s07("Success", 2), new s07("Danger", 3), new s07("Warning", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    s07 EF5;

    public static s07 valueOf(String str) {
        return (s07) Enum.valueOf(s07.class, str);
    }

    public static s07[] values() {
        return (s07[]) q.clone();
    }
}
