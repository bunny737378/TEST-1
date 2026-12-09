package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class z2i {
    public static final z2i q;
    public static final z2i t;
    public static final z2i u;
    public static final /* synthetic */ z2i[] v;

    static {
        z2i z2iVar = new z2i("MOVIE", 0);
        q = z2iVar;
        z2i z2iVar2 = new z2i("SHOW", 1);
        t = z2iVar2;
        z2i z2iVar3 = new z2i("PERSON", 2);
        u = z2iVar3;
        v = new z2i[]{z2iVar, z2iVar2, z2iVar3};
    }

    public static z2i valueOf(String str) {
        return (z2i) Enum.valueOf(z2i.class, str);
    }

    public static z2i[] values() {
        return (z2i[]) v.clone();
    }
}
