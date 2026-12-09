package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class xpb extends rv5 {
    private static final xpb DEFAULT_INSTANCE;
    private static volatile t4b PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private j67 strings_ = agc.w;

    static {
        xpb xpbVar = new xpb();
        DEFAULT_INSTANCE = xpbVar;
        rv5.i(xpb.class, xpbVar);
    }

    public static xpb m() {
        return DEFAULT_INSTANCE;
    }

    public static wpb o() {
        return (wpb) ((lv5) DEFAULT_INSTANCE.b(5));
    }

    @Override // defpackage.rv5
    public final Object b(int i) {
        t4b ov5Var;
        int iE = lra.E(i);
        if (iE == 0) {
            return (byte) 1;
        }
        if (iE == 2) {
            return new wxc(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
        }
        if (iE == 3) {
            return new xpb();
        }
        if (iE == 4) {
            return new wpb(DEFAULT_INSTANCE);
        }
        if (iE == 5) {
            return DEFAULT_INSTANCE;
        }
        if (iE != 6) {
            throw null;
        }
        t4b t4bVar = PARSER;
        if (t4bVar != null) {
            return t4bVar;
        }
        synchronized (xpb.class) {
            ov5Var = PARSER;
            if (ov5Var == null) {
                ov5Var = new ov5(DEFAULT_INSTANCE);
                PARSER = ov5Var;
            }
        }
        return ov5Var;
    }

    public final void l(Iterable iterable) {
        j67 j67VarF = this.strings_;
        if (!((agc) j67VarF).q) {
            agc agcVar = (agc) j67VarF;
            j67VarF = agcVar.f(agcVar.u << 1);
            this.strings_ = j67VarF;
        }
        byte[] bArr = m67.a;
        if (iterable instanceof hp7) {
            ((hp7) iterable).j();
            w46.o();
            return;
        }
        if (iterable instanceof brb) {
            ((agc) j67VarF).addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (j67VarF instanceof ArrayList) {
                ((ArrayList) j67VarF).ensureCapacity(((agc) j67VarF).u + size);
            } else if (j67VarF instanceof agc) {
                agc agcVar2 = (agc) j67VarF;
                int i = agcVar2.u + size;
                Object[] objArr = agcVar2.t;
                if (i > objArr.length) {
                    if (objArr.length == 0) {
                        agcVar2.t = new Object[Math.max(i, 10)];
                    } else {
                        int length = objArr.length;
                        while (length < i) {
                            length = bjb.c(length, 3, 2, 1, 10);
                        }
                        agcVar2.t = Arrays.copyOf(agcVar2.t, length);
                    }
                }
            }
        }
        agc agcVar3 = (agc) j67VarF;
        int i2 = agcVar3.u;
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    lv5.d(agcVar3, i2);
                    throw null;
                }
                agcVar3.add(obj);
            }
            return;
        }
        List list = (List) iterable;
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            Object obj2 = list.get(i3);
            if (obj2 == null) {
                lv5.d(agcVar3, i2);
                throw null;
            }
            agcVar3.add(obj2);
        }
    }

    public final j67 n() {
        return this.strings_;
    }
}
