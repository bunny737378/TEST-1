package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class nu9 extends la3 {
    public int A;
    public mv9 v;
    public ArrayList w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ mv9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu9(mv9 mv9Var, la3 la3Var) {
        super(la3Var);
        this.z = mv9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return mv9.w(this.z, null, this);
    }
}
