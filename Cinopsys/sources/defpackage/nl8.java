package defpackage;

import java.util.Iterator;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public final class nl8 extends k0 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ nl8(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.k0
    public final int b() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((ol8) obj).a.groupCount() + 1;
            default:
                return ((xcb) obj).t;
        }
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.q) {
            case 0:
                if (obj == null ? true : obj instanceof kl8) {
                    return super.contains((kl8) obj);
                }
                return false;
            default:
                return ((xcb) this.t).containsValue(obj);
        }
    }

    public final kl8 d(int i) {
        Matcher matcher = ((ol8) this.t).a;
        u47 u47VarB0 = zsk.b0(matcher.start(i), matcher.end(i));
        if (u47VarB0.q < 0) {
            return null;
        }
        String strGroup = matcher.group(i);
        strGroup.getClass();
        return new kl8(strGroup, u47VarB0);
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        switch (this.q) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.q) {
            case 0:
                return new ggi(new hgi(new df0(bn1.E(this), (byte) 1), new or4(this, (byte) 28)));
            default:
                return new pdb(((xcb) this.t).q);
        }
    }
}
