package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class u2k extends la3 {
    public final /* synthetic */ v2k A;
    public int B;
    public String v;
    public LinkedHashMap w;
    public LinkedHashSet x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2k(v2k v2kVar, la3 la3Var) {
        super(la3Var);
        this.A = v2kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.b(this, null, null);
    }
}
