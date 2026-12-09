package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ue {
    public static final ue q;
    public static final ue t;
    public static final /* synthetic */ ue[] u;

    /* JADX INFO: Fake field, exist only in values array */
    ue EF0;

    static {
        ue ueVar = new ue("ACTIVITY", 0);
        ue ueVar2 = new ue("BROADCAST", 1);
        q = ueVar2;
        ue ueVar3 = new ue("SERVICE", 2);
        ue ueVar4 = new ue("FOREGROUND_SERVICE", 3);
        ue ueVar5 = new ue("CALLBACK", 4);
        t = ueVar5;
        u = new ue[]{ueVar, ueVar2, ueVar3, ueVar4, ueVar5};
    }

    public static ue valueOf(String str) {
        return (ue) Enum.valueOf(ue.class, str);
    }

    public static ue[] values() {
        return (ue[]) u.clone();
    }
}
