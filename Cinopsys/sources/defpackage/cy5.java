package defpackage;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cy5 {
    public static final cy5 a = new cy5();
    public static final v4a b = new v4a();
    public static final LinkedHashMap c = new LinkedHashMap();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Context context, uj7 uj7Var, String str, la3 la3Var) {
        yx5 yx5Var;
        v4a v4aVar;
        File fileK;
        if (la3Var instanceof yx5) {
            yx5Var = (yx5) la3Var;
            int i = yx5Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                yx5Var.B = i - Integer.MIN_VALUE;
            } else {
                yx5Var = new yx5(this, la3Var);
            }
        } else {
            yx5Var = new yx5(this, la3Var);
        }
        Object obj = yx5Var.z;
        int i2 = yx5Var.B;
        if (i2 == 0) {
            d26.N(obj);
            yx5Var.v = context;
            yx5Var.w = uj7Var;
            yx5Var.x = str;
            v4aVar = b;
            yx5Var.y = v4aVar;
            yx5Var.B = 1;
            Object objC = v4aVar.c(yx5Var);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            v4a v4aVar2 = yx5Var.y;
            str = yx5Var.x;
            uj7Var = yx5Var.w;
            Context context2 = yx5Var.v;
            d26.N(obj);
            v4aVar = v4aVar2;
            context = context2;
        }
        try {
            c.remove(str);
            switch (uj7Var.a) {
                case 0:
                    fileK = e9e.k(context, str);
                    break;
                default:
                    fileK = rn3.M(context, str);
                    break;
            }
            fileK.delete();
            return woi.a;
        } finally {
            v4aVar.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Context context, uj7 uj7Var, String str, la3 la3Var) throws Throwable {
        zx5 zx5Var;
        v4a v4aVar;
        t4a t4aVar;
        Throwable th;
        Object obj;
        String str2;
        Map map;
        if (la3Var instanceof zx5) {
            zx5Var = (zx5) la3Var;
            int i = zx5Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                zx5Var.B = i - Integer.MIN_VALUE;
            } else {
                zx5Var = new zx5(this, la3Var);
            }
        } else {
            zx5Var = new zx5(this, la3Var);
        }
        Object obj2 = zx5Var.z;
        int i2 = zx5Var.B;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                zx5Var.v = context;
                zx5Var.w = uj7Var;
                zx5Var.x = str;
                v4aVar = b;
                zx5Var.y = v4aVar;
                zx5Var.B = 1;
                if (v4aVar.c(zx5Var) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = zx5Var.x;
                map = (Map) zx5Var.w;
                t4aVar = (t4a) zx5Var.v;
                try {
                    d26.N(obj2);
                    obj = (eo3) obj2;
                    map.put(str2, obj);
                    obj.getClass();
                    eo3 eo3Var = (eo3) obj;
                    t4aVar.g(null);
                    return eo3Var;
                } catch (Throwable th2) {
                    th = th2;
                    t4aVar.g(null);
                    throw th;
                }
            }
            v4a v4aVar2 = zx5Var.y;
            str = zx5Var.x;
            uj7Var = (uj7) zx5Var.w;
            Context context2 = (Context) zx5Var.v;
            d26.N(obj2);
            v4aVar = v4aVar2;
            context = context2;
            LinkedHashMap linkedHashMap = c;
            obj = linkedHashMap.get(str);
            if (obj == null) {
                zx5Var.v = v4aVar;
                zx5Var.w = linkedHashMap;
                zx5Var.x = str;
                zx5Var.y = null;
                zx5Var.B = 2;
                Object objA = uj7Var.a(context, str);
                if (objA != jc3Var) {
                    String str3 = str;
                    t4aVar = v4aVar;
                    obj2 = objA;
                    str2 = str3;
                    map = linkedHashMap;
                    obj = (eo3) obj2;
                    map.put(str2, obj);
                }
                return jc3Var;
            }
            t4aVar = v4aVar;
            obj.getClass();
            eo3 eo3Var2 = (eo3) obj;
            t4aVar.g(null);
            return eo3Var2;
        } catch (Throwable th3) {
            t4aVar = v4aVar;
            th = th3;
            t4aVar.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Context context, uj7 uj7Var, String str, la3 la3Var) {
        ay5 ay5Var;
        if (la3Var instanceof ay5) {
            ay5Var = (ay5) la3Var;
            int i = ay5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ay5Var.x = i - Integer.MIN_VALUE;
            } else {
                ay5Var = new ay5(this, la3Var);
            }
        } else {
            ay5Var = new ay5(this, la3Var);
        }
        Object objB = ay5Var.v;
        int i2 = ay5Var.x;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objB);
            ay5Var.x = 1;
            objB = b(context, uj7Var, str, ay5Var);
            if (objB != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objB);
                return objB;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objB);
        rg5 rg5VarB = ((eo3) objB).b();
        ay5Var.x = 2;
        Object objV = bf3.v(rg5VarB, ay5Var);
        return objV == obj ? obj : objV;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, uj7 uj7Var, String str, p6 p6Var, la3 la3Var) throws Throwable {
        by5 by5Var;
        if (la3Var instanceof by5) {
            by5Var = (by5) la3Var;
            int i = by5Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                by5Var.y = i - Integer.MIN_VALUE;
            } else {
                by5Var = new by5(this, la3Var);
            }
        } else {
            by5Var = new by5(this, la3Var);
        }
        Object objB = by5Var.w;
        int i2 = by5Var.y;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objB);
            by5Var.v = p6Var;
            by5Var.y = 1;
            objB = b(context, uj7Var, str, by5Var);
            if (objB != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objB);
                return objB;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        p6Var = by5Var.v;
        d26.N(objB);
        by5Var.v = null;
        by5Var.y = 2;
        Object objC = ((eo3) objB).c(by5Var, p6Var);
        return objC == obj ? obj : objC;
    }
}
