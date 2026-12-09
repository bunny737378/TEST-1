package defpackage;

import android.util.LruCache;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z3g implements fje {
    public static final LruCache f = new LruCache(128);
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public z3g(float f2, float f3, float f4, float f5) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f5;
        this.e = 0.6f;
    }

    @Override // defpackage.fje
    public final uua a(long j, eh7 eh7Var, w04 w04Var) {
        boolean z;
        eh7Var.getClass();
        w04Var.getClass();
        int i = (int) (j >> 32);
        if (Float.intBitsToFloat(i) > 0.0f) {
            int i2 = (int) (4294967295L & j);
            if (Float.intBitsToFloat(i2) > 0.0f) {
                float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
                boolean z2 = eh7Var == eh7.q;
                float fIntBitsToFloat = Float.intBitsToFloat(i);
                float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                float f2 = this.b;
                float f3 = this.a;
                float fT = zsk.t(w04Var.y0(z2 ? f3 : f2), 0.0f, fMin);
                float fT2 = zsk.t(w04Var.y0(z2 ? f2 : f3), 0.0f, fMin);
                float f4 = this.d;
                float f5 = this.c;
                float fT3 = zsk.t(w04Var.y0(z2 ? f5 : f4), 0.0f, fMin);
                float fT4 = zsk.t(w04Var.y0(z2 ? f4 : f5), 0.0f, fMin);
                List listO = bn1.O(new cf4(f3), new cf4(f2), new cf4(f5), new cf4(f4));
                if (!listO.isEmpty()) {
                    Iterator it = listO.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        if (cf4.b(((cf4) it.next()).q, 16.0f) >= 0) {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = true;
                    break;
                }
                y3g y3gVar = new y3g(fIntBitsToFloat, fIntBitsToFloat2, fT, fT2, fT3, fT4, this.e, z);
                LruCache lruCache = f;
                uua uuaVar = (uua) lruCache.get(y3gVar);
                if (uuaVar != null) {
                    return uuaVar;
                }
                uua uuaVarA = y3gVar.a();
                lruCache.put(y3gVar, uuaVarA);
                return uuaVarA;
            }
        }
        return new sua(qgl.g(0L, j));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z3g)) {
            return false;
        }
        z3g z3gVar = (z3g) obj;
        return cf4.c(this.a, z3gVar.a) && cf4.c(this.b, z3gVar.b) && cf4.c(this.c, z3gVar.c) && cf4.c(this.d, z3gVar.d) && this.e == z3gVar.e;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public z3g(float f2) {
        this(f2, f2, f2, f2);
    }
}
