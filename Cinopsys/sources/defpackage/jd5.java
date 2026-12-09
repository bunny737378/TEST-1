package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class jd5 {
    public final hgc a;
    public Integer b = null;

    public jd5(hgc hgcVar) {
        this.a = hgcVar;
    }

    public static boolean a(ArrayList arrayList, e4 e4Var) {
        String strC = e4Var.c();
        String strD = e4Var.d();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e4 e4Var2 = (e4) obj;
            if (e4Var2.c().equals(strC) && e4Var2.d().equals(strD)) {
                return true;
            }
        }
        return false;
    }

    public final ArrayList b() {
        jo joVar = (jo) ((io) this.a.get());
        joVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : joVar.a.a.f("frc", "")) {
            rx6 rx6Var = huk.a;
            ual.p(bundle);
            ho hoVar = new ho();
            String str = (String) rqh.P(bundle, "origin", String.class, null);
            ual.p(str);
            hoVar.a = str;
            String str2 = (String) rqh.P(bundle, "name", String.class, null);
            ual.p(str2);
            hoVar.b = str2;
            hoVar.c = rqh.P(bundle, "value", Object.class, null);
            hoVar.d = (String) rqh.P(bundle, "trigger_event_name", String.class, null);
            hoVar.e = ((Long) rqh.P(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            hoVar.f = (String) rqh.P(bundle, "timed_out_event_name", String.class, null);
            hoVar.g = (Bundle) rqh.P(bundle, "timed_out_event_params", Bundle.class, null);
            hoVar.h = (String) rqh.P(bundle, "triggered_event_name", String.class, null);
            hoVar.i = (Bundle) rqh.P(bundle, "triggered_event_params", Bundle.class, null);
            hoVar.j = ((Long) rqh.P(bundle, "time_to_live", Long.class, 0L)).longValue();
            hoVar.k = (String) rqh.P(bundle, "expired_event_name", String.class, null);
            hoVar.l = (Bundle) rqh.P(bundle, "expired_event_params", Bundle.class, null);
            hoVar.n = ((Boolean) rqh.P(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            hoVar.m = ((Long) rqh.P(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            hoVar.o = ((Long) rqh.P(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(hoVar);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x025a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0263  */
    /* JADX WARN: Code duplicated, block: B:116:0x026c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0273  */
    /* JADX WARN: Code duplicated, block: B:122:0x0283  */
    /* JADX WARN: Code duplicated, block: B:125:0x028c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0295  */
    /* JADX WARN: Code duplicated, block: B:131:0x029e  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:173:0x02db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:86:0x0201  */
    /* JADX WARN: Code duplicated, block: B:88:0x0207  */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0211  */
    /* JADX WARN: Code duplicated, block: B:96:0x0223  */
    public final void c(ArrayList arrayList) throws d4 {
        ObjectOutputStream objectOutputStream;
        ObjectInputStream objectInputStream;
        String str;
        String str2;
        String str3;
        String str4;
        Bundle bundle;
        String str5;
        String str6;
        Object obj;
        String str7;
        String str8;
        Bundle bundle2;
        String str9;
        Bundle bundle3;
        String str10;
        Bundle bundle4;
        hgc hgcVar = this.a;
        if (hgcVar.get() == null) {
            throw new d4("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(e4.b((Map) obj2));
        }
        if (arrayList2.isEmpty()) {
            if (hgcVar.get() == null) {
                throw new d4("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
            }
            ArrayList arrayListB = b();
            int size2 = arrayListB.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayListB.get(i2);
                i2++;
                String str11 = ((ho) obj3).b;
                uyk uykVar = ((jo) ((io) hgcVar.get())).a.a;
                uykVar.c(new cxk(uykVar, str11, (String) null, (Bundle) null));
            }
            return;
        }
        if (hgcVar.get() == null) {
            throw new d4("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
        ArrayList arrayListB2 = b();
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayListB2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj4 = arrayListB2.get(i3);
            i3++;
            arrayList3.add(e4.a((ho) obj4));
        }
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList3.size();
        int i4 = 0;
        while (i4 < size4) {
            Object obj5 = arrayList3.get(i4);
            i4++;
            e4 e4Var = (e4) obj5;
            if (!a(arrayList2, e4Var)) {
                arrayList4.add(e4Var.e());
            }
        }
        int size5 = arrayList4.size();
        int i5 = 0;
        while (i5 < size5) {
            Object obj6 = arrayList4.get(i5);
            i5++;
            String str12 = ((ho) obj6).b;
            uyk uykVar2 = ((jo) ((io) hgcVar.get())).a.a;
            uykVar2.c(new cxk(uykVar2, str12, (String) null, (Bundle) null));
        }
        ArrayList arrayList5 = new ArrayList();
        int size6 = arrayList2.size();
        int i6 = 0;
        while (i6 < size6) {
            Object obj7 = arrayList2.get(i6);
            i6++;
            e4 e4Var2 = (e4) obj7;
            if (!a(arrayList3, e4Var2)) {
                arrayList5.add(e4Var2);
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(b());
        Integer numValueOf = this.b;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(((jo) ((io) hgcVar.get())).a.a.b("frc"));
            this.b = numValueOf;
        }
        int iIntValue = numValueOf.intValue();
        int size7 = arrayList5.size();
        int i7 = 0;
        while (i7 < size7) {
            int i8 = i7 + 1;
            e4 e4Var3 = (e4) arrayList5.get(i7);
            while (arrayDeque.size() >= iIntValue) {
                String str13 = ((ho) arrayDeque.pollFirst()).b;
                uyk uykVar3 = ((jo) ((io) hgcVar.get())).a.a;
                uykVar3.c(new cxk(uykVar3, str13, (String) null, (Bundle) null));
            }
            ho hoVarE = e4Var3.e();
            jo joVar = (jo) ((io) hgcVar.get());
            joVar.getClass();
            rx6 rx6Var = huk.a;
            String str14 = hoVarE.a;
            if (str14 != null && !str14.isEmpty()) {
                Object obj8 = hoVarE.c;
                if (obj8 != null) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeObject(obj8);
                            objectOutputStream.flush();
                            objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                            try {
                                Object object = objectInputStream.readObject();
                                try {
                                    objectOutputStream.close();
                                    objectInputStream.close();
                                } catch (IOException | ClassNotFoundException unused) {
                                    object = null;
                                }
                                if (object != null) {
                                    if (!huk.c.contains(str14)) {
                                        str = hoVarE.b;
                                        if (!"_ce1".equals(str) || "_ce2".equals(str)) {
                                            if (str14.equals("fcm") || str14.equals("frc")) {
                                                str2 = hoVarE.k;
                                                if ((str2 != null || (huk.a(str2, hoVarE.l) && huk.b(str14, hoVarE.k, hoVarE.l))) && (((str3 = hoVarE.h) == null || (huk.a(str3, hoVarE.i) && huk.b(str14, hoVarE.h, hoVarE.i))) && ((str4 = hoVarE.f) == null || (huk.a(str4, hoVarE.g) && huk.b(str14, hoVarE.f, hoVarE.g))))) {
                                                    AppMeasurementSdk appMeasurementSdk = joVar.a;
                                                    bundle = new Bundle();
                                                    str5 = hoVarE.a;
                                                    if (str5 != null) {
                                                        bundle.putString("origin", str5);
                                                    }
                                                    str6 = hoVarE.b;
                                                    if (str6 != null) {
                                                        bundle.putString("name", str6);
                                                    }
                                                    obj = hoVarE.c;
                                                    if (obj != null) {
                                                        rqh.N(bundle, obj);
                                                    }
                                                    str7 = hoVarE.d;
                                                    if (str7 != null) {
                                                        bundle.putString("trigger_event_name", str7);
                                                    }
                                                    bundle.putLong("trigger_timeout", hoVarE.e);
                                                    str8 = hoVarE.f;
                                                    if (str8 != null) {
                                                        bundle.putString("timed_out_event_name", str8);
                                                    }
                                                    bundle2 = hoVarE.g;
                                                    if (bundle2 != null) {
                                                        bundle.putBundle("timed_out_event_params", bundle2);
                                                    }
                                                    str9 = hoVarE.h;
                                                    if (str9 != null) {
                                                        bundle.putString("triggered_event_name", str9);
                                                    }
                                                    bundle3 = hoVarE.i;
                                                    if (bundle3 != null) {
                                                        bundle.putBundle("triggered_event_params", bundle3);
                                                    }
                                                    bundle.putLong("time_to_live", hoVarE.j);
                                                    str10 = hoVarE.k;
                                                    if (str10 != null) {
                                                        bundle.putString("expired_event_name", str10);
                                                    }
                                                    bundle4 = hoVarE.l;
                                                    if (bundle4 != null) {
                                                        bundle.putBundle("expired_event_params", bundle4);
                                                    }
                                                    bundle.putLong("creation_timestamp", hoVarE.m);
                                                    bundle.putBoolean("active", hoVarE.n);
                                                    bundle.putLong("triggered_timestamp", hoVarE.o);
                                                    uyk uykVar4 = appMeasurementSdk.a;
                                                    uykVar4.c(new bxk(uykVar4, bundle));
                                                }
                                            }
                                        } else if ("_ln".equals(str)) {
                                            if (str14.equals("fcm") || str14.equals("fiam")) {
                                                str2 = hoVarE.k;
                                                if (str2 != null) {
                                                    AppMeasurementSdk appMeasurementSdk2 = joVar.a;
                                                    bundle = new Bundle();
                                                    str5 = hoVarE.a;
                                                    if (str5 != null) {
                                                        bundle.putString("origin", str5);
                                                    }
                                                    str6 = hoVarE.b;
                                                    if (str6 != null) {
                                                        bundle.putString("name", str6);
                                                    }
                                                    obj = hoVarE.c;
                                                    if (obj != null) {
                                                        rqh.N(bundle, obj);
                                                    }
                                                    str7 = hoVarE.d;
                                                    if (str7 != null) {
                                                        bundle.putString("trigger_event_name", str7);
                                                    }
                                                    bundle.putLong("trigger_timeout", hoVarE.e);
                                                    str8 = hoVarE.f;
                                                    if (str8 != null) {
                                                        bundle.putString("timed_out_event_name", str8);
                                                    }
                                                    bundle2 = hoVarE.g;
                                                    if (bundle2 != null) {
                                                        bundle.putBundle("timed_out_event_params", bundle2);
                                                    }
                                                    str9 = hoVarE.h;
                                                    if (str9 != null) {
                                                        bundle.putString("triggered_event_name", str9);
                                                    }
                                                    bundle3 = hoVarE.i;
                                                    if (bundle3 != null) {
                                                        bundle.putBundle("triggered_event_params", bundle3);
                                                    }
                                                    bundle.putLong("time_to_live", hoVarE.j);
                                                    str10 = hoVarE.k;
                                                    if (str10 != null) {
                                                        bundle.putString("expired_event_name", str10);
                                                    }
                                                    bundle4 = hoVarE.l;
                                                    if (bundle4 != null) {
                                                        bundle.putBundle("expired_event_params", bundle4);
                                                    }
                                                    bundle.putLong("creation_timestamp", hoVarE.m);
                                                    bundle.putBoolean("active", hoVarE.n);
                                                    bundle.putLong("triggered_timestamp", hoVarE.o);
                                                    uyk uykVar5 = appMeasurementSdk2.a;
                                                    uykVar5.c(new bxk(uykVar5, bundle));
                                                } else {
                                                    AppMeasurementSdk appMeasurementSdk3 = joVar.a;
                                                    bundle = new Bundle();
                                                    str5 = hoVarE.a;
                                                    if (str5 != null) {
                                                        bundle.putString("origin", str5);
                                                    }
                                                    str6 = hoVarE.b;
                                                    if (str6 != null) {
                                                        bundle.putString("name", str6);
                                                    }
                                                    obj = hoVarE.c;
                                                    if (obj != null) {
                                                        rqh.N(bundle, obj);
                                                    }
                                                    str7 = hoVarE.d;
                                                    if (str7 != null) {
                                                        bundle.putString("trigger_event_name", str7);
                                                    }
                                                    bundle.putLong("trigger_timeout", hoVarE.e);
                                                    str8 = hoVarE.f;
                                                    if (str8 != null) {
                                                        bundle.putString("timed_out_event_name", str8);
                                                    }
                                                    bundle2 = hoVarE.g;
                                                    if (bundle2 != null) {
                                                        bundle.putBundle("timed_out_event_params", bundle2);
                                                    }
                                                    str9 = hoVarE.h;
                                                    if (str9 != null) {
                                                        bundle.putString("triggered_event_name", str9);
                                                    }
                                                    bundle3 = hoVarE.i;
                                                    if (bundle3 != null) {
                                                        bundle.putBundle("triggered_event_params", bundle3);
                                                    }
                                                    bundle.putLong("time_to_live", hoVarE.j);
                                                    str10 = hoVarE.k;
                                                    if (str10 != null) {
                                                        bundle.putString("expired_event_name", str10);
                                                    }
                                                    bundle4 = hoVarE.l;
                                                    if (bundle4 != null) {
                                                        bundle.putBundle("expired_event_params", bundle4);
                                                    }
                                                    bundle.putLong("creation_timestamp", hoVarE.m);
                                                    bundle.putBoolean("active", hoVarE.n);
                                                    bundle.putLong("triggered_timestamp", hoVarE.o);
                                                    uyk uykVar6 = appMeasurementSdk3.a;
                                                    uykVar6.c(new bxk(uykVar6, bundle));
                                                }
                                            }
                                        } else if (!huk.e.contains(str)) {
                                            d2d d2dVar = huk.f;
                                            int i9 = d2dVar.v;
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < i9) {
                                                    boolean zMatches = str.matches((String) d2dVar.get(i10));
                                                    i10++;
                                                    if (zMatches) {
                                                    }
                                                } else {
                                                    str2 = hoVarE.k;
                                                    if (str2 != null) {
                                                        AppMeasurementSdk appMeasurementSdk4 = joVar.a;
                                                        bundle = new Bundle();
                                                        str5 = hoVarE.a;
                                                        if (str5 != null) {
                                                            bundle.putString("origin", str5);
                                                        }
                                                        str6 = hoVarE.b;
                                                        if (str6 != null) {
                                                            bundle.putString("name", str6);
                                                        }
                                                        obj = hoVarE.c;
                                                        if (obj != null) {
                                                            rqh.N(bundle, obj);
                                                        }
                                                        str7 = hoVarE.d;
                                                        if (str7 != null) {
                                                            bundle.putString("trigger_event_name", str7);
                                                        }
                                                        bundle.putLong("trigger_timeout", hoVarE.e);
                                                        str8 = hoVarE.f;
                                                        if (str8 != null) {
                                                            bundle.putString("timed_out_event_name", str8);
                                                        }
                                                        bundle2 = hoVarE.g;
                                                        if (bundle2 != null) {
                                                            bundle.putBundle("timed_out_event_params", bundle2);
                                                        }
                                                        str9 = hoVarE.h;
                                                        if (str9 != null) {
                                                            bundle.putString("triggered_event_name", str9);
                                                        }
                                                        bundle3 = hoVarE.i;
                                                        if (bundle3 != null) {
                                                            bundle.putBundle("triggered_event_params", bundle3);
                                                        }
                                                        bundle.putLong("time_to_live", hoVarE.j);
                                                        str10 = hoVarE.k;
                                                        if (str10 != null) {
                                                            bundle.putString("expired_event_name", str10);
                                                        }
                                                        bundle4 = hoVarE.l;
                                                        if (bundle4 != null) {
                                                            bundle.putBundle("expired_event_params", bundle4);
                                                        }
                                                        bundle.putLong("creation_timestamp", hoVarE.m);
                                                        bundle.putBoolean("active", hoVarE.n);
                                                        bundle.putLong("triggered_timestamp", hoVarE.o);
                                                        uyk uykVar7 = appMeasurementSdk4.a;
                                                        uykVar7.c(new bxk(uykVar7, bundle));
                                                    } else {
                                                        AppMeasurementSdk appMeasurementSdk5 = joVar.a;
                                                        bundle = new Bundle();
                                                        str5 = hoVarE.a;
                                                        if (str5 != null) {
                                                            bundle.putString("origin", str5);
                                                        }
                                                        str6 = hoVarE.b;
                                                        if (str6 != null) {
                                                            bundle.putString("name", str6);
                                                        }
                                                        obj = hoVarE.c;
                                                        if (obj != null) {
                                                            rqh.N(bundle, obj);
                                                        }
                                                        str7 = hoVarE.d;
                                                        if (str7 != null) {
                                                            bundle.putString("trigger_event_name", str7);
                                                        }
                                                        bundle.putLong("trigger_timeout", hoVarE.e);
                                                        str8 = hoVarE.f;
                                                        if (str8 != null) {
                                                            bundle.putString("timed_out_event_name", str8);
                                                        }
                                                        bundle2 = hoVarE.g;
                                                        if (bundle2 != null) {
                                                            bundle.putBundle("timed_out_event_params", bundle2);
                                                        }
                                                        str9 = hoVarE.h;
                                                        if (str9 != null) {
                                                            bundle.putString("triggered_event_name", str9);
                                                        }
                                                        bundle3 = hoVarE.i;
                                                        if (bundle3 != null) {
                                                            bundle.putBundle("triggered_event_params", bundle3);
                                                        }
                                                        bundle.putLong("time_to_live", hoVarE.j);
                                                        str10 = hoVarE.k;
                                                        if (str10 != null) {
                                                            bundle.putString("expired_event_name", str10);
                                                        }
                                                        bundle4 = hoVarE.l;
                                                        if (bundle4 != null) {
                                                            bundle.putBundle("expired_event_params", bundle4);
                                                        }
                                                        bundle.putLong("creation_timestamp", hoVarE.m);
                                                        bundle.putBoolean("active", hoVarE.n);
                                                        bundle.putLong("triggered_timestamp", hoVarE.o);
                                                        uyk uykVar8 = appMeasurementSdk5.a;
                                                        uykVar8.c(new bxk(uykVar8, bundle));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (objectOutputStream != null) {
                                    objectOutputStream.close();
                                }
                                if (objectInputStream != null) {
                                    objectInputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            objectInputStream = null;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        objectOutputStream = null;
                        objectInputStream = null;
                    }
                } else if (!huk.c.contains(str14)) {
                    str = hoVarE.b;
                    if ("_ce1".equals(str)) {
                        if (str14.equals("fcm")) {
                            str2 = hoVarE.k;
                            if (str2 != null) {
                                AppMeasurementSdk appMeasurementSdk6 = joVar.a;
                                bundle = new Bundle();
                                str5 = hoVarE.a;
                                if (str5 != null) {
                                    bundle.putString("origin", str5);
                                }
                                str6 = hoVarE.b;
                                if (str6 != null) {
                                    bundle.putString("name", str6);
                                }
                                obj = hoVarE.c;
                                if (obj != null) {
                                    rqh.N(bundle, obj);
                                }
                                str7 = hoVarE.d;
                                if (str7 != null) {
                                    bundle.putString("trigger_event_name", str7);
                                }
                                bundle.putLong("trigger_timeout", hoVarE.e);
                                str8 = hoVarE.f;
                                if (str8 != null) {
                                    bundle.putString("timed_out_event_name", str8);
                                }
                                bundle2 = hoVarE.g;
                                if (bundle2 != null) {
                                    bundle.putBundle("timed_out_event_params", bundle2);
                                }
                                str9 = hoVarE.h;
                                if (str9 != null) {
                                    bundle.putString("triggered_event_name", str9);
                                }
                                bundle3 = hoVarE.i;
                                if (bundle3 != null) {
                                    bundle.putBundle("triggered_event_params", bundle3);
                                }
                                bundle.putLong("time_to_live", hoVarE.j);
                                str10 = hoVarE.k;
                                if (str10 != null) {
                                    bundle.putString("expired_event_name", str10);
                                }
                                bundle4 = hoVarE.l;
                                if (bundle4 != null) {
                                    bundle.putBundle("expired_event_params", bundle4);
                                }
                                bundle.putLong("creation_timestamp", hoVarE.m);
                                bundle.putBoolean("active", hoVarE.n);
                                bundle.putLong("triggered_timestamp", hoVarE.o);
                                uyk uykVar9 = appMeasurementSdk6.a;
                                uykVar9.c(new bxk(uykVar9, bundle));
                            } else {
                                AppMeasurementSdk appMeasurementSdk7 = joVar.a;
                                bundle = new Bundle();
                                str5 = hoVarE.a;
                                if (str5 != null) {
                                    bundle.putString("origin", str5);
                                }
                                str6 = hoVarE.b;
                                if (str6 != null) {
                                    bundle.putString("name", str6);
                                }
                                obj = hoVarE.c;
                                if (obj != null) {
                                    rqh.N(bundle, obj);
                                }
                                str7 = hoVarE.d;
                                if (str7 != null) {
                                    bundle.putString("trigger_event_name", str7);
                                }
                                bundle.putLong("trigger_timeout", hoVarE.e);
                                str8 = hoVarE.f;
                                if (str8 != null) {
                                    bundle.putString("timed_out_event_name", str8);
                                }
                                bundle2 = hoVarE.g;
                                if (bundle2 != null) {
                                    bundle.putBundle("timed_out_event_params", bundle2);
                                }
                                str9 = hoVarE.h;
                                if (str9 != null) {
                                    bundle.putString("triggered_event_name", str9);
                                }
                                bundle3 = hoVarE.i;
                                if (bundle3 != null) {
                                    bundle.putBundle("triggered_event_params", bundle3);
                                }
                                bundle.putLong("time_to_live", hoVarE.j);
                                str10 = hoVarE.k;
                                if (str10 != null) {
                                    bundle.putString("expired_event_name", str10);
                                }
                                bundle4 = hoVarE.l;
                                if (bundle4 != null) {
                                    bundle.putBundle("expired_event_params", bundle4);
                                }
                                bundle.putLong("creation_timestamp", hoVarE.m);
                                bundle.putBoolean("active", hoVarE.n);
                                bundle.putLong("triggered_timestamp", hoVarE.o);
                                uyk uykVar10 = appMeasurementSdk7.a;
                                uykVar10.c(new bxk(uykVar10, bundle));
                            }
                        } else {
                            str2 = hoVarE.k;
                            if (str2 != null) {
                                AppMeasurementSdk appMeasurementSdk8 = joVar.a;
                                bundle = new Bundle();
                                str5 = hoVarE.a;
                                if (str5 != null) {
                                    bundle.putString("origin", str5);
                                }
                                str6 = hoVarE.b;
                                if (str6 != null) {
                                    bundle.putString("name", str6);
                                }
                                obj = hoVarE.c;
                                if (obj != null) {
                                    rqh.N(bundle, obj);
                                }
                                str7 = hoVarE.d;
                                if (str7 != null) {
                                    bundle.putString("trigger_event_name", str7);
                                }
                                bundle.putLong("trigger_timeout", hoVarE.e);
                                str8 = hoVarE.f;
                                if (str8 != null) {
                                    bundle.putString("timed_out_event_name", str8);
                                }
                                bundle2 = hoVarE.g;
                                if (bundle2 != null) {
                                    bundle.putBundle("timed_out_event_params", bundle2);
                                }
                                str9 = hoVarE.h;
                                if (str9 != null) {
                                    bundle.putString("triggered_event_name", str9);
                                }
                                bundle3 = hoVarE.i;
                                if (bundle3 != null) {
                                    bundle.putBundle("triggered_event_params", bundle3);
                                }
                                bundle.putLong("time_to_live", hoVarE.j);
                                str10 = hoVarE.k;
                                if (str10 != null) {
                                    bundle.putString("expired_event_name", str10);
                                }
                                bundle4 = hoVarE.l;
                                if (bundle4 != null) {
                                    bundle.putBundle("expired_event_params", bundle4);
                                }
                                bundle.putLong("creation_timestamp", hoVarE.m);
                                bundle.putBoolean("active", hoVarE.n);
                                bundle.putLong("triggered_timestamp", hoVarE.o);
                                uyk uykVar11 = appMeasurementSdk8.a;
                                uykVar11.c(new bxk(uykVar11, bundle));
                            } else {
                                AppMeasurementSdk appMeasurementSdk9 = joVar.a;
                                bundle = new Bundle();
                                str5 = hoVarE.a;
                                if (str5 != null) {
                                    bundle.putString("origin", str5);
                                }
                                str6 = hoVarE.b;
                                if (str6 != null) {
                                    bundle.putString("name", str6);
                                }
                                obj = hoVarE.c;
                                if (obj != null) {
                                    rqh.N(bundle, obj);
                                }
                                str7 = hoVarE.d;
                                if (str7 != null) {
                                    bundle.putString("trigger_event_name", str7);
                                }
                                bundle.putLong("trigger_timeout", hoVarE.e);
                                str8 = hoVarE.f;
                                if (str8 != null) {
                                    bundle.putString("timed_out_event_name", str8);
                                }
                                bundle2 = hoVarE.g;
                                if (bundle2 != null) {
                                    bundle.putBundle("timed_out_event_params", bundle2);
                                }
                                str9 = hoVarE.h;
                                if (str9 != null) {
                                    bundle.putString("triggered_event_name", str9);
                                }
                                bundle3 = hoVarE.i;
                                if (bundle3 != null) {
                                    bundle.putBundle("triggered_event_params", bundle3);
                                }
                                bundle.putLong("time_to_live", hoVarE.j);
                                str10 = hoVarE.k;
                                if (str10 != null) {
                                    bundle.putString("expired_event_name", str10);
                                }
                                bundle4 = hoVarE.l;
                                if (bundle4 != null) {
                                    bundle.putBundle("expired_event_params", bundle4);
                                }
                                bundle.putLong("creation_timestamp", hoVarE.m);
                                bundle.putBoolean("active", hoVarE.n);
                                bundle.putLong("triggered_timestamp", hoVarE.o);
                                uyk uykVar12 = appMeasurementSdk9.a;
                                uykVar12.c(new bxk(uykVar12, bundle));
                            }
                        }
                    } else if (str14.equals("fcm")) {
                        str2 = hoVarE.k;
                        if (str2 != null) {
                            AppMeasurementSdk appMeasurementSdk10 = joVar.a;
                            bundle = new Bundle();
                            str5 = hoVarE.a;
                            if (str5 != null) {
                                bundle.putString("origin", str5);
                            }
                            str6 = hoVarE.b;
                            if (str6 != null) {
                                bundle.putString("name", str6);
                            }
                            obj = hoVarE.c;
                            if (obj != null) {
                                rqh.N(bundle, obj);
                            }
                            str7 = hoVarE.d;
                            if (str7 != null) {
                                bundle.putString("trigger_event_name", str7);
                            }
                            bundle.putLong("trigger_timeout", hoVarE.e);
                            str8 = hoVarE.f;
                            if (str8 != null) {
                                bundle.putString("timed_out_event_name", str8);
                            }
                            bundle2 = hoVarE.g;
                            if (bundle2 != null) {
                                bundle.putBundle("timed_out_event_params", bundle2);
                            }
                            str9 = hoVarE.h;
                            if (str9 != null) {
                                bundle.putString("triggered_event_name", str9);
                            }
                            bundle3 = hoVarE.i;
                            if (bundle3 != null) {
                                bundle.putBundle("triggered_event_params", bundle3);
                            }
                            bundle.putLong("time_to_live", hoVarE.j);
                            str10 = hoVarE.k;
                            if (str10 != null) {
                                bundle.putString("expired_event_name", str10);
                            }
                            bundle4 = hoVarE.l;
                            if (bundle4 != null) {
                                bundle.putBundle("expired_event_params", bundle4);
                            }
                            bundle.putLong("creation_timestamp", hoVarE.m);
                            bundle.putBoolean("active", hoVarE.n);
                            bundle.putLong("triggered_timestamp", hoVarE.o);
                            uyk uykVar13 = appMeasurementSdk10.a;
                            uykVar13.c(new bxk(uykVar13, bundle));
                        } else {
                            AppMeasurementSdk appMeasurementSdk11 = joVar.a;
                            bundle = new Bundle();
                            str5 = hoVarE.a;
                            if (str5 != null) {
                                bundle.putString("origin", str5);
                            }
                            str6 = hoVarE.b;
                            if (str6 != null) {
                                bundle.putString("name", str6);
                            }
                            obj = hoVarE.c;
                            if (obj != null) {
                                rqh.N(bundle, obj);
                            }
                            str7 = hoVarE.d;
                            if (str7 != null) {
                                bundle.putString("trigger_event_name", str7);
                            }
                            bundle.putLong("trigger_timeout", hoVarE.e);
                            str8 = hoVarE.f;
                            if (str8 != null) {
                                bundle.putString("timed_out_event_name", str8);
                            }
                            bundle2 = hoVarE.g;
                            if (bundle2 != null) {
                                bundle.putBundle("timed_out_event_params", bundle2);
                            }
                            str9 = hoVarE.h;
                            if (str9 != null) {
                                bundle.putString("triggered_event_name", str9);
                            }
                            bundle3 = hoVarE.i;
                            if (bundle3 != null) {
                                bundle.putBundle("triggered_event_params", bundle3);
                            }
                            bundle.putLong("time_to_live", hoVarE.j);
                            str10 = hoVarE.k;
                            if (str10 != null) {
                                bundle.putString("expired_event_name", str10);
                            }
                            bundle4 = hoVarE.l;
                            if (bundle4 != null) {
                                bundle.putBundle("expired_event_params", bundle4);
                            }
                            bundle.putLong("creation_timestamp", hoVarE.m);
                            bundle.putBoolean("active", hoVarE.n);
                            bundle.putLong("triggered_timestamp", hoVarE.o);
                            uyk uykVar14 = appMeasurementSdk11.a;
                            uykVar14.c(new bxk(uykVar14, bundle));
                        }
                    } else {
                        str2 = hoVarE.k;
                        if (str2 != null) {
                            AppMeasurementSdk appMeasurementSdk12 = joVar.a;
                            bundle = new Bundle();
                            str5 = hoVarE.a;
                            if (str5 != null) {
                                bundle.putString("origin", str5);
                            }
                            str6 = hoVarE.b;
                            if (str6 != null) {
                                bundle.putString("name", str6);
                            }
                            obj = hoVarE.c;
                            if (obj != null) {
                                rqh.N(bundle, obj);
                            }
                            str7 = hoVarE.d;
                            if (str7 != null) {
                                bundle.putString("trigger_event_name", str7);
                            }
                            bundle.putLong("trigger_timeout", hoVarE.e);
                            str8 = hoVarE.f;
                            if (str8 != null) {
                                bundle.putString("timed_out_event_name", str8);
                            }
                            bundle2 = hoVarE.g;
                            if (bundle2 != null) {
                                bundle.putBundle("timed_out_event_params", bundle2);
                            }
                            str9 = hoVarE.h;
                            if (str9 != null) {
                                bundle.putString("triggered_event_name", str9);
                            }
                            bundle3 = hoVarE.i;
                            if (bundle3 != null) {
                                bundle.putBundle("triggered_event_params", bundle3);
                            }
                            bundle.putLong("time_to_live", hoVarE.j);
                            str10 = hoVarE.k;
                            if (str10 != null) {
                                bundle.putString("expired_event_name", str10);
                            }
                            bundle4 = hoVarE.l;
                            if (bundle4 != null) {
                                bundle.putBundle("expired_event_params", bundle4);
                            }
                            bundle.putLong("creation_timestamp", hoVarE.m);
                            bundle.putBoolean("active", hoVarE.n);
                            bundle.putLong("triggered_timestamp", hoVarE.o);
                            uyk uykVar15 = appMeasurementSdk12.a;
                            uykVar15.c(new bxk(uykVar15, bundle));
                        } else {
                            AppMeasurementSdk appMeasurementSdk13 = joVar.a;
                            bundle = new Bundle();
                            str5 = hoVarE.a;
                            if (str5 != null) {
                                bundle.putString("origin", str5);
                            }
                            str6 = hoVarE.b;
                            if (str6 != null) {
                                bundle.putString("name", str6);
                            }
                            obj = hoVarE.c;
                            if (obj != null) {
                                rqh.N(bundle, obj);
                            }
                            str7 = hoVarE.d;
                            if (str7 != null) {
                                bundle.putString("trigger_event_name", str7);
                            }
                            bundle.putLong("trigger_timeout", hoVarE.e);
                            str8 = hoVarE.f;
                            if (str8 != null) {
                                bundle.putString("timed_out_event_name", str8);
                            }
                            bundle2 = hoVarE.g;
                            if (bundle2 != null) {
                                bundle.putBundle("timed_out_event_params", bundle2);
                            }
                            str9 = hoVarE.h;
                            if (str9 != null) {
                                bundle.putString("triggered_event_name", str9);
                            }
                            bundle3 = hoVarE.i;
                            if (bundle3 != null) {
                                bundle.putBundle("triggered_event_params", bundle3);
                            }
                            bundle.putLong("time_to_live", hoVarE.j);
                            str10 = hoVarE.k;
                            if (str10 != null) {
                                bundle.putString("expired_event_name", str10);
                            }
                            bundle4 = hoVarE.l;
                            if (bundle4 != null) {
                                bundle.putBundle("expired_event_params", bundle4);
                            }
                            bundle.putLong("creation_timestamp", hoVarE.m);
                            bundle.putBoolean("active", hoVarE.n);
                            bundle.putLong("triggered_timestamp", hoVarE.o);
                            uyk uykVar16 = appMeasurementSdk13.a;
                            uykVar16.c(new bxk(uykVar16, bundle));
                        }
                    }
                }
            }
            arrayDeque.offer(hoVarE);
            i7 = i8;
        }
    }
}
