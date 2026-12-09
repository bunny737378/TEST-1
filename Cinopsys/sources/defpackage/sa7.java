package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sa7 implements aq4 {
    public static final qa7 f;
    public static final qa7 g;
    public final HashMap a;
    public final HashMap b;
    public final pa7 c;
    public boolean d;
    public static final pa7 e = new pa7((byte) 0);
    public static final ra7 h = new ra7();

    /* JADX WARN: Type inference failed for: r0v1, types: [qa7] */
    /* JADX WARN: Type inference failed for: r0v2, types: [qa7] */
    static {
        final byte b = 0;
        f = new lwi() { // from class: qa7
            @Override // defpackage.zp4
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case 0:
                        ((mwi) obj2).b((String) obj);
                        break;
                    default:
                        ((mwi) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        g = new lwi() { // from class: qa7
            @Override // defpackage.zp4
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case 0:
                        ((mwi) obj2).b((String) obj);
                        break;
                    default:
                        ((mwi) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public sa7() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, h);
        map.remove(Date.class);
    }

    public final aq4 a(Class cls, nka nkaVar) {
        this.a.put(cls, nkaVar);
        this.b.remove(cls);
        return this;
    }
}
