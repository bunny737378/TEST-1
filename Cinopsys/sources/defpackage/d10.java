package defpackage;

import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class d10 implements kv3 {
    public final zv6 a;
    public final yra b;
    public final boolean c;

    public d10(zv6 zv6Var, yra yraVar, boolean z) {
        this.a = zv6Var;
        this.b = yraVar;
        this.c = z;
    }

    public static final Drawable b(d10 d10Var, j1d j1dVar) {
        zv6 zv6VarV = as4.V(d10Var.a, d10Var.c);
        try {
            ImageDecoder.Source sourceP = es.p(zv6VarV, d10Var.b, true);
            if (sourceP == null) {
                wp1 wp1VarY = zv6VarV.Y();
                try {
                    wp1VarY.request(Long.MAX_VALUE);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) wp1VarY.b().t);
                    while (!wp1VarY.b().t()) {
                        wp1VarY.b().read(byteBufferAllocateDirect);
                    }
                    byteBufferAllocateDirect.flip();
                    wp1VarY.close();
                    sourceP = ImageDecoder.createSource(byteBufferAllocateDirect);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        nal.g(wp1VarY, th);
                        throw th2;
                    }
                }
            }
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceP, new a10(d10Var, j1dVar));
            bv3.l(zv6VarV, null);
            return drawableDecodeDrawable;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                bv3.l(zv6VarV, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.kv3
    public final Object a(ja3 ja3Var) {
        z00 z00Var;
        j1d j1dVar;
        Object objO;
        j1d j1dVar2;
        if (ja3Var instanceof z00) {
            z00Var = (z00) ja3Var;
            int i = z00Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                z00Var.y = i - Integer.MIN_VALUE;
            } else {
                z00Var = new z00(this, (la3) ja3Var);
            }
        } else {
            z00Var = new z00(this, (la3) ja3Var);
        }
        Object obj = z00Var.w;
        int i2 = z00Var.y;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            j1dVar = new j1d();
            e5 e5Var = new e5(this, j1dVar, (byte) 8);
            z00Var.v = j1dVar;
            z00Var.y = 1;
            objO = tl8.O(e5Var, z00Var);
            if (objO != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            j1d j1dVar3 = z00Var.v;
            d26.N(obj);
            objO = obj;
            j1dVar = j1dVar3;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j1dVar2 = z00Var.v;
            d26.N(obj);
        }
        return new gv3(qgl.j((Drawable) obj), j1dVar2.q);
        z00Var.v = j1dVar;
        z00Var.y = 2;
        Object objC = c((Drawable) objO, z00Var);
        if (objC != obj2) {
            j1d j1dVar4 = j1dVar;
            obj = objC;
            j1dVar2 = j1dVar4;
            return new gv3(qgl.j((Drawable) obj), j1dVar2.q);
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Drawable drawable, la3 la3Var) {
        b10 b10Var;
        if (la3Var instanceof b10) {
            b10Var = (b10) la3Var;
            int i = b10Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                b10Var.y = i - Integer.MIN_VALUE;
            } else {
                b10Var = new b10(this, la3Var);
            }
        } else {
            b10Var = new b10(this, la3Var);
        }
        Object obj = b10Var.w;
        int i2 = b10Var.y;
        yra yraVar = this.b;
        if (i2 == 0) {
            d26.N(obj);
            if (!(drawable instanceof AnimatedImageDrawable)) {
                return drawable;
            }
            w25 w25Var = wpa.z0;
            if (((Number) leg.q0(yraVar, w25Var)).intValue() != -2) {
                ((AnimatedImageDrawable) drawable).setRepeatCount(((Number) leg.q0(yraVar, w25Var)).intValue());
            }
            et5 et5Var = (et5) leg.q0(yraVar, wpa.B0);
            et5 et5Var2 = (et5) leg.q0(yraVar, wpa.C0);
            if (et5Var != null || et5Var2 != null) {
                ay3 ay3Var = xc4.a;
                e76 e76Var = ji8.a.x;
                c10 c10Var = new c10(drawable, et5Var, et5Var2, null);
                b10Var.v = drawable;
                b10Var.y = 1;
                Object objT = i53.T(e76Var, c10Var, b10Var);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            drawable = (Drawable) b10Var.v;
            d26.N(obj);
        }
        return new xnd(drawable, yraVar.c);
    }
}
