package defpackage;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class umk extends tmk {
    public static final Map d;
    public final flk c;

    static {
        EnumMap enumMap = new EnumMap(flk.class);
        for (flk flkVar : flk.values()) {
            umk[] umkVarArr = new umk[10];
            for (int i = 0; i < 10; i++) {
                umkVarArr[i] = new umk(i, flkVar, glk.e);
            }
            enumMap.put(flkVar, umkVarArr);
        }
        d = Collections.unmodifiableMap(enumMap);
    }

    public umk(int i, flk flkVar, glk glkVar) {
        super(glkVar, i);
        jn4.j0("format char", flkVar);
        this.c = flkVar;
        if (glkVar.c()) {
            return;
        }
        int i2 = flkVar.q;
        i2 = glkVar.f() ? i2 & 65503 : i2;
        StringBuilder sb = new StringBuilder("%");
        glkVar.g(sb);
        sb.append((char) i2);
    }

    public static umk d(int i, flk flkVar, glk glkVar) {
        if (i >= 10 || !glkVar.c()) {
            return new umk(i, flkVar, glkVar);
        }
        umk[] umkVarArr = (umk[]) d.get(flkVar);
        jn4.j0("default parameter", umkVarArr);
        return umkVarArr[i];
    }

    @Override // defpackage.tmk
    public final void a(clk clkVar, Object obj) {
        clkVar.a(obj, this.c, this.b);
    }
}
