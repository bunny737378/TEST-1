package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class j7e {
    public static final j7e q;
    public static final j7e t;
    public static final j7e u;
    public static final /* synthetic */ j7e[] v;

    static {
        j7e j7eVar = new j7e("Left", 0);
        q = j7eVar;
        j7e j7eVar2 = new j7e("Middle", 1);
        t = j7eVar2;
        j7e j7eVar3 = new j7e("Right", 2);
        u = j7eVar3;
        v = new j7e[]{j7eVar, j7eVar2, j7eVar3};
    }

    public static j7e valueOf(String str) {
        return (j7e) Enum.valueOf(j7e.class, str);
    }

    public static j7e[] values() {
        return (j7e[]) v.clone();
    }
}
