package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class vc8 {
    public static final ArrayList j = ql2.f1(bn1.N(null), wv0.z);
    public final eo3 a;
    public final qpb b;
    public final qpb c;
    public final qpb d;
    public final pc8 e;
    public final cc8 f;
    public final cc8 g;
    public final pc8 h;
    public final pc8 i;

    public vc8(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new qpb("local_profile_name");
        this.c = new qpb("local_profile_username");
        this.d = new qpb("local_profile_bio");
        this.e = new pc8(eo3Var.b(), this, (byte) 0);
        this.f = c(null);
        byte b = 2;
        this.g = new cc8(eo3Var.b(), this, null, b);
        eo3Var.b();
        this.h = new pc8(eo3Var.b(), this, (byte) 1);
        this.i = new pc8(eo3Var.b(), this, b);
    }

    public static qpb b(wv0 wv0Var) {
        return new qpb(ul8.T(wv0Var, "local_profile_avatar_path"));
    }

    public static qpb d(wv0 wv0Var) {
        return new qpb(ul8.T(wv0Var, "local_profile_avatar_placement"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(la3 la3Var) {
        zb8 zb8Var;
        if (la3Var instanceof zb8) {
            zb8Var = (zb8) la3Var;
            int i = zb8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zb8Var.x = i - Integer.MIN_VALUE;
            } else {
                zb8Var = new zb8(this, la3Var);
            }
        } else {
            zb8Var = new zb8(this, la3Var);
        }
        Object objV = zb8Var.v;
        int i2 = zb8Var.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            zb8Var.x = 1;
            objV = bf3.v(rg5VarB, zb8Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        t3a t3aVar = (t3a) objV;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = j;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String str = (String) t3aVar.c(b((wv0) obj));
            if (str == null || xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                linkedHashSet.add(str);
            }
        }
        return linkedHashSet;
    }

    public final cc8 c(wv0 wv0Var) {
        return new cc8(this.a.b(), this, wv0Var, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(Collection collection, String str, String str2, la3 la3Var) {
        hc8 hc8Var;
        if (la3Var instanceof hc8) {
            hc8Var = (hc8) la3Var;
            int i = hc8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hc8Var.x = i - Integer.MIN_VALUE;
            } else {
                hc8Var = new hc8(this, la3Var);
            }
        } else {
            hc8Var = new hc8(this, la3Var);
        }
        Object obj = hc8Var.v;
        int i2 = hc8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            gc1 gc1Var = new gc1(collection, this, str, str2, (ja3) null);
            hc8Var.x = 1;
            Object objE = jn4.E(this.a, gc1Var, hc8Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(wv0 wv0Var, ev6 ev6Var, la3 la3Var) {
        ic8 ic8Var;
        if (la3Var instanceof ic8) {
            ic8Var = (ic8) la3Var;
            int i = ic8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ic8Var.x = i - Integer.MIN_VALUE;
            } else {
                ic8Var = new ic8(this, la3Var);
            }
        } else {
            ic8Var = new ic8(this, la3Var);
        }
        Object obj = ic8Var.v;
        int i2 = ic8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xh xhVar = new xh((Object) ev6Var, (Object) this, (Object) wv0Var, (ja3) null, (byte) 17);
            ic8Var.x = 1;
            Object objE = jn4.E(this.a, xhVar, ic8Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, la3 la3Var) {
        jc8 jc8Var;
        if (la3Var instanceof jc8) {
            jc8Var = (jc8) la3Var;
            int i = jc8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jc8Var.x = i - Integer.MIN_VALUE;
            } else {
                jc8Var = new jc8(this, la3Var);
            }
        } else {
            jc8Var = new jc8(this, la3Var);
        }
        Object obj = jc8Var.v;
        int i2 = jc8Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kc8 kc8Var = new kc8(str, this, ja3Var, (byte) 0);
            jc8Var.x = 1;
            Object objE = jn4.E(this.a, kc8Var, jc8Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, la3 la3Var) {
        lc8 lc8Var;
        if (la3Var instanceof lc8) {
            lc8Var = (lc8) la3Var;
            int i = lc8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lc8Var.x = i - Integer.MIN_VALUE;
            } else {
                lc8Var = new lc8(this, la3Var);
            }
        } else {
            lc8Var = new lc8(this, la3Var);
        }
        Object obj = lc8Var.v;
        int i2 = lc8Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            kc8 kc8Var = new kc8(str, this, ja3Var, b);
            lc8Var.x = 1;
            Object objE = jn4.E(this.a, kc8Var, lc8Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, la3 la3Var) {
        mc8 mc8Var;
        if (la3Var instanceof mc8) {
            mc8Var = (mc8) la3Var;
            int i = mc8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mc8Var.x = i - Integer.MIN_VALUE;
            } else {
                mc8Var = new mc8(this, la3Var);
            }
        } else {
            mc8Var = new mc8(this, la3Var);
        }
        Object obj = mc8Var.v;
        int i2 = mc8Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kc8 kc8Var = new kc8(str, this, ja3Var, (byte) 2);
            mc8Var.x = 1;
            Object objE = jn4.E(this.a, kc8Var, mc8Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
