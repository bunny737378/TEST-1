package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class opj extends la3 {
    public Map A;
    public ArrayList B;
    public Iterator C;
    public emj D;
    public boolean E;
    public long F;
    public /* synthetic */ Object G;
    public final /* synthetic */ gqj H;
    public int I;
    public boolean v;
    public boolean w;
    public Set x;
    public List y;
    public Set z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public opj(gqj gqjVar, la3 la3Var) {
        super(la3Var);
        this.H = gqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.g(false, null, false, this);
    }
}
