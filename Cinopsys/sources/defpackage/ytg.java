package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ytg extends la3 {
    public int A;
    public wv0 v;
    public List w;
    public ArrayList x;
    public /* synthetic */ Object y;
    public final /* synthetic */ bug z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytg(bug bugVar, la3 la3Var) {
        super(la3Var);
        this.z = bugVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(null, null, this);
    }
}
