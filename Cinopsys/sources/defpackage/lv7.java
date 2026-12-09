package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class lv7 implements b9e {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ lv7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return new kv7(this);
            case 1:
                return new f9e(obj, (byte) 0);
            default:
                return new jv7((CharSequence) obj);
        }
    }
}
