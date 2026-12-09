package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yt8 extends la3 {
    public int A;
    public String v;
    public List w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ au8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt8(au8 au8Var, la3 la3Var) {
        super(la3Var);
        this.z = au8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.c(null, this);
    }
}
