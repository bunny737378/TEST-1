package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class hv2 {
    public static final hv2 q;
    public static final HashMap t;
    public static final /* synthetic */ hv2[] u;

    /* JADX INFO: Fake field, exist only in values array */
    hv2 EF0;

    static {
        hv2 hv2Var = new hv2("X86_32", 0);
        hv2 hv2Var2 = new hv2("X86_64", 1);
        hv2 hv2Var3 = new hv2("ARM_UNKNOWN", 2);
        hv2 hv2Var4 = new hv2("PPC", 3);
        hv2 hv2Var5 = new hv2("PPC64", 4);
        hv2 hv2Var6 = new hv2("ARMV6", 5);
        hv2 hv2Var7 = new hv2("ARMV7", 6);
        hv2 hv2Var8 = new hv2("UNKNOWN", 7);
        q = hv2Var8;
        hv2 hv2Var9 = new hv2("ARMV7S", 8);
        hv2 hv2Var10 = new hv2("ARM64", 9);
        u = new hv2[]{hv2Var, hv2Var2, hv2Var3, hv2Var4, hv2Var5, hv2Var6, hv2Var7, hv2Var8, hv2Var9, hv2Var10};
        HashMap map = new HashMap(4);
        t = map;
        map.put("armeabi-v7a", hv2Var7);
        map.put("armeabi", hv2Var6);
        map.put("arm64-v8a", hv2Var10);
        map.put("x86", hv2Var);
    }

    public static hv2 valueOf(String str) {
        return (hv2) Enum.valueOf(hv2.class, str);
    }

    public static hv2[] values() {
        return (hv2[]) u.clone();
    }
}
