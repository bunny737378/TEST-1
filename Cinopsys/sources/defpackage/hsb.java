package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hsb {
    public final Context a;
    public final cvg b;
    public final int c;
    public final cvg d;
    public final cvg e;
    public boolean f;

    public hsb(Context context, gwi gwiVar) {
        context.getClass();
        gwiVar.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new cvg(new et5(this) { // from class: gsb
            public final /* synthetic */ hsb t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b2 = b;
                hsb hsbVar = this.t;
                switch (b2) {
                    case 0:
                        return ((jsb) hsbVar.e.getValue()).a;
                    default:
                        return i70.b(hsbVar.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new cvg(new qs7(gwiVar, (byte) 12));
        final byte b2 = 1;
        this.e = new cvg(new et5(this) { // from class: gsb
            public final /* synthetic */ hsb t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b3 = b2;
                hsb hsbVar = this.t;
                switch (b3) {
                    case 0:
                        return ((jsb) hsbVar.e.getValue()).a;
                    default:
                        return i70.b(hsbVar.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final String b() {
        Object value = this.d.getValue();
        value.getClass();
        return (String) value;
    }

    public final Map c(Map map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new fsb(Process.myPid(), b()));
            return jk8.c0(linkedHashMap);
        }
        Map mapSingletonMap = Collections.singletonMap(a(), new fsb(Process.myPid(), b()));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
