package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class bpb {
    public static final bpb q;
    public static final bpb t;
    public static final /* synthetic */ bpb[] u;

    static {
        bpb bpbVar = new bpb("EXACT", 0);
        q = bpbVar;
        bpb bpbVar2 = new bpb("INEXACT", 1);
        t = bpbVar2;
        u = new bpb[]{bpbVar, bpbVar2};
    }

    public static bpb valueOf(String str) {
        return (bpb) Enum.valueOf(bpb.class, str);
    }

    public static bpb[] values() {
        return (bpb[]) u.clone();
    }
}
