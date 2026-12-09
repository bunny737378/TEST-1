package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class x5i extends la3 {
    public int A;
    public LinkedHashSet v;
    public Set w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f7i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5i(f7i f7iVar, la3 la3Var) {
        super(la3Var);
        this.z = f7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.c(null, this);
    }
}
