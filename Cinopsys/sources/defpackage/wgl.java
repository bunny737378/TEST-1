package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class wgl extends rkk {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wgl(String str, Class cls, boolean z, boolean z2, byte b) {
        super(str, cls, z, z2);
        this.f = b;
    }

    @Override // defpackage.rkk
    public final void a(Iterator it, hlk hlkVar) {
        switch (this.f) {
            case 0:
                if (it.hasNext()) {
                    Object next = it.next();
                    boolean zHasNext = it.hasNext();
                    String str = this.a;
                    if (!zHasNext) {
                        hlkVar.a(str, next);
                    } else {
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(next);
                        do {
                            sb.append(',');
                            sb.append(it.next());
                        } while (it.hasNext());
                        sb.append(']');
                        hlkVar.a(str, sb.toString());
                    }
                }
                break;
            default:
                super.a(it, hlkVar);
                break;
        }
    }

    @Override // defpackage.rkk
    public final void b(Object obj, hlk hlkVar) {
        switch (this.f) {
            case 1:
                qmk qmkVar = (qmk) obj;
                if (qmkVar != null) {
                    omk omkVar = qmkVar.a.u;
                    omkVar.getClass();
                    olk olkVar = new olk(omkVar, (byte) 1);
                    while (olkVar.hasNext()) {
                        Map.Entry entry = (Map.Entry) olkVar.next();
                        if (((Set) entry.getValue()).isEmpty()) {
                            hlkVar.a((String) entry.getKey(), null);
                        } else {
                            Iterator it = ((Set) entry.getValue()).iterator();
                            while (it.hasNext()) {
                                hlkVar.a((String) entry.getKey(), it.next());
                            }
                        }
                    }
                }
                break;
            default:
                super.b(obj, hlkVar);
                break;
        }
    }
}
