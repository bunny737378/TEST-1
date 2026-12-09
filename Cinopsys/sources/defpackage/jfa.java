package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class jfa extends la3 {
    public int A;
    public ArrayList v;
    public Iterator w;
    public h3i x;
    public /* synthetic */ Object y;
    public final /* synthetic */ kfa z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jfa(kfa kfaVar, la3 la3Var) {
        super(la3Var);
        this.z = kfaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.E(null, this);
    }
}
