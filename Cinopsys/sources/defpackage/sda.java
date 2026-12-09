package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class sda extends la3 {
    public int A;
    public aea v;
    public HashSet w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ aea z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sda(aea aeaVar, la3 la3Var) {
        super(la3Var);
        this.z = aeaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return aea.e(this.z, null, this);
    }
}
