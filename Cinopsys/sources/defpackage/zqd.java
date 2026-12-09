package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class zqd {
    public static final zqd q;
    public static final zqd t;
    public static final /* synthetic */ zqd[] u;

    static {
        zqd zqdVar = new zqd("BACKWARD", 0);
        q = zqdVar;
        zqd zqdVar2 = new zqd("FORWARD", 1);
        t = zqdVar2;
        u = new zqd[]{zqdVar, zqdVar2};
    }

    public static zqd valueOf(String str) {
        return (zqd) Enum.valueOf(zqd.class, str);
    }

    public static zqd[] values() {
        return (zqd[]) u.clone();
    }
}
