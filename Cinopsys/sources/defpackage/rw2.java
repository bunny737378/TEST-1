package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface rw2 {
    default Object a(Class cls) {
        return g(plc.a(cls));
    }

    default Set b(plc plcVar) {
        return (Set) d(plcVar).get();
    }

    default hgc c(Class cls) {
        return f(plc.a(cls));
    }

    hgc d(plc plcVar);

    wra e(plc plcVar);

    hgc f(plc plcVar);

    default Object g(plc plcVar) {
        hgc hgcVarF = f(plcVar);
        if (hgcVarF == null) {
            return null;
        }
        return hgcVarF.get();
    }
}
