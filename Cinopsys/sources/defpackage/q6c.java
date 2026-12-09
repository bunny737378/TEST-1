package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q6c {
    public final eo3 a;
    public final ph5 b;
    public static final qpb c = new qpb("progress_last_tab_is_shows");
    public static final qpb d = new qpb("progress_last_media_tab");
    public static final qpb e = new qpb("progress_movie_sub_tab");
    public static final qpb f = new qpb("progress_show_sub_tab");
    public static final qpb g = new qpb("progress_anime_sub_tab");
    public static final qpb h = new qpb("progress_movie_watched_sort");
    public static final qpb i = new qpb("progress_movie_watched_direction");
    public static final qpb j = new qpb("progress_movie_watchlist_sort");
    public static final qpb k = new qpb("progress_movie_watchlist_direction");
    public static final qpb l = new qpb("progress_show_watching_sort");
    public static final qpb m = new qpb("progress_show_watching_direction");
    public static final qpb n = new qpb("progress_show_watchlist_sort");
    public static final qpb o = new qpb("progress_show_watchlist_direction");
    public static final qpb p = new qpb("progress_show_watched_sort");
    public static final qpb q = new qpb("progress_show_watched_direction");
    public static final qpb r = new qpb("progress_anime_watching_sort");
    public static final qpb s = new qpb("progress_anime_watching_direction");
    public static final qpb t = new qpb("progress_anime_watchlist_sort");
    public static final qpb u = new qpb("progress_anime_watchlist_direction");
    public static final qpb v = new qpb("progress_anime_watched_sort");
    public static final qpb w = new qpb("progress_anime_watched_direction");
    public static final qpb x = new qpb("anime_watching_on_hold_only");
    public static final qpb y = new qpb("progress_personal_lists_sort");
    public static final qpb z = new qpb("progress_personal_lists_direction");
    public static final qpb A = new qpb("progress_liked_lists_sort");
    public static final qpb B = new qpb("progress_liked_lists_direction");
    public static final qpb C = new qpb("progress_smart_lists_sort");
    public static final qpb D = new qpb("progress_smart_lists_direction");
    public static final qpb E = new qpb("active_backend");
    public static final qpb F = new qpb("progress_movie_calendar_filter");
    public static final qpb G = new qpb("progress_show_calendar_filter");
    public static final qpb H = new qpb("progress_anime_calendar_filter");
    public static final qpb I = new qpb("progress_show_calendar_episode_type");
    public static final qpb J = new qpb("progress_anime_calendar_episode_type");
    public static final qpb K = new qpb("movie_watchlist_released_only");
    public static final qpb L = new qpb("show_watching_on_hold_only");
    public static final qpb M = new qpb("show_watched_disabled_statuses");
    public static final qpb N = new qpb("anime_watched_disabled_statuses");
    public static final qpb O = new qpb("show_watchlist_released_only");
    public static final qpb P = new qpb("progress_movie_genres");
    public static final qpb Q = new qpb("progress_show_genres");
    public static final qpb R = new qpb("progress_anime_genres");
    public static final qpb S = new qpb("progress_movie_providers");
    public static final qpb T = new qpb("progress_show_providers");
    public static final qpb U = new qpb("progress_anime_providers");
    public static final qpb V = new qpb("progress_movie_dropped_sort");
    public static final qpb W = new qpb("progress_movie_dropped_direction");
    public static final qpb X = new qpb("progress_show_dropped_sort");
    public static final qpb Y = new qpb("progress_show_dropped_direction");
    public static final qpb Z = new qpb("progress_anime_dropped_sort");
    public static final qpb a0 = new qpb("progress_anime_dropped_direction");
    public static final qpb b0 = new qpb("progress_layout_style");
    public static final qpb c0 = new qpb("progress_layout_style_map");
    public static final qpb d0 = new qpb("progress_collapsed_sections");
    public static final qpb e0 = new qpb("progress_next_episode_type");
    public static final qpb f0 = new qpb("progress_hide_caught_up");

    public q6c(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new ph5(eo3Var.b(), this, (byte) 7);
    }

    public static wv0 a(t3a t3aVar) {
        Object acdVar;
        String str = (String) t3aVar.c(E);
        if (str != null) {
            try {
                acdVar = wv0.valueOf(str);
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            wv0 wv0Var = (wv0) acdVar;
            if (wv0Var != null) {
                return wv0Var;
            }
        }
        wv0.Companion.getClass();
        return wv0.q;
    }

    public static deb b(String str) {
        if (str == null) {
            return deb.v;
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList(rl2.t0(listM1, 10));
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            arrayList.add(xcg.y1((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!xcg.X0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return ayc.m0(arrayList2);
    }

    public static Map c(String str) {
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                List listM1 = xcg.m1(str, new String[]{";"}, 6);
                ArrayList arrayList = new ArrayList();
                Iterator it = listM1.iterator();
                while (it.hasNext()) {
                    List listM2 = xcg.m1((String) it.next(), new String[]{"="}, 6);
                    k3b k3bVar = (listM2.size() != 2 || xcg.X0((CharSequence) listM2.get(0)) || xcg.X0((CharSequence) listM2.get(1))) ? null : new k3b(listM2.get(0), listM2.get(1));
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                }
                return jk8.b0(arrayList);
            }
        }
        return np4.q;
    }

    public static deb d(String str) {
        if (str == null) {
            return deb.v;
        }
        List listM1 = xcg.m1(str, new String[]{","}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM1.iterator();
        while (it.hasNext()) {
            Integer numH0 = edg.H0(xcg.y1((String) it.next()).toString());
            if (numH0 != null) {
                arrayList.add(numH0);
            }
        }
        return ayc.m0(arrayList);
    }

    public static i1g e(String str, i1g i1gVar) {
        Object next;
        if (str != null) {
            ws4 ws4Var = i1g.v;
            g2 g2VarE = tb2.e(ws4Var, ws4Var);
            do {
                if (!g2VarE.hasNext()) {
                    next = null;
                    break;
                }
                next = g2VarE.next();
            } while (!e77.i(((i1g) next).name(), str));
            i1g i1gVar2 = (i1g) next;
            if (i1gVar2 != null) {
                return i1gVar2;
            }
        }
        return i1gVar;
    }

    public static m9c f(String str, m9c m9cVar) {
        Object next;
        if (str != null) {
            ws4 ws4Var = m9c.D;
            g2 g2VarE = tb2.e(ws4Var, ws4Var);
            do {
                if (!g2VarE.hasNext()) {
                    next = null;
                    break;
                }
                next = g2VarE.next();
            } while (!e77.i(((m9c) next).name(), str));
            m9c m9cVar2 = (m9c) next;
            if (m9cVar2 != null) {
                return m9cVar2;
            }
        }
        return m9cVar;
    }

    public static deb g(t3a t3aVar, String str) {
        String str2 = (String) tb2.j(t3aVar, lra.p(str, "_", a(t3aVar).name()));
        if (str2 == null) {
            str2 = (String) tb2.j(t3aVar, str);
        }
        return b(str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(Set set, la3 la3Var) {
        u5c u5cVar;
        if (la3Var instanceof u5c) {
            u5cVar = (u5c) la3Var;
            int i2 = u5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                u5cVar = new u5c(this, la3Var);
            }
        } else {
            u5cVar = new u5c(this, la3Var);
        }
        Object obj = u5cVar.v;
        int i3 = u5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 7);
            u5cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, u5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(String str, la3 la3Var) {
        v5c v5cVar;
        if (la3Var instanceof v5c) {
            v5cVar = (v5c) la3Var;
            int i2 = v5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                v5cVar = new v5c(this, la3Var);
            }
        } else {
            v5cVar = new v5c(this, la3Var);
        }
        Object obj = v5cVar.v;
        int i3 = v5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 28);
            v5cVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, v5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        w5c w5cVar;
        if (la3Var instanceof w5c) {
            w5cVar = (w5c) la3Var;
            int i2 = w5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                w5cVar = new w5c(this, la3Var);
            }
        } else {
            w5cVar = new w5c(this, la3Var);
        }
        Object obj = w5cVar.v;
        int i3 = w5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, (byte) 3);
            w5cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, w5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        x5c x5cVar;
        if (la3Var instanceof x5c) {
            x5cVar = (x5c) la3Var;
            int i2 = x5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                x5cVar = new x5c(this, la3Var);
            }
        } else {
            x5cVar = new x5c(this, la3Var);
        }
        Object obj = x5cVar.v;
        int i3 = x5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, (byte) 4);
            x5cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, x5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(boolean z2, la3 la3Var) {
        y5c y5cVar;
        if (la3Var instanceof y5c) {
            y5cVar = (y5c) la3Var;
            int i2 = y5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                y5cVar = new y5c(this, la3Var);
            }
        } else {
            y5cVar = new y5c(this, la3Var);
        }
        Object obj = y5cVar.v;
        int i3 = y5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z2, ja3Var, (byte) 18);
            y5cVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, y5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(v4c v4cVar, la3 la3Var) {
        z5c z5cVar;
        if (la3Var instanceof z5c) {
            z5cVar = (z5c) la3Var;
            int i2 = z5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                z5cVar = new z5c(this, la3Var);
            }
        } else {
            z5cVar = new z5c(this, la3Var);
        }
        Object obj = z5cVar.v;
        int i3 = z5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(v4cVar, ja3Var, (byte) 9);
            z5cVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, z5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(String str, i1g i1gVar, la3 la3Var) {
        a6c a6cVar;
        if (la3Var instanceof a6c) {
            a6cVar = (a6c) la3Var;
            int i2 = a6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                a6cVar = new a6c(this, la3Var);
            }
        } else {
            a6cVar = new a6c(this, la3Var);
        }
        Object obj = a6cVar.v;
        int i3 = a6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            a5c a5cVar = new a5c(str, i1gVar, ja3Var, (byte) 3);
            a6cVar.x = 1;
            Object objE = jn4.E(this.a, a5cVar, a6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(lv1 lv1Var, kv1 kv1Var, la3 la3Var) {
        b6c b6cVar;
        if (la3Var instanceof b6c) {
            b6cVar = (b6c) la3Var;
            int i2 = b6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                b6cVar = new b6c(this, la3Var);
            }
        } else {
            b6cVar = new b6c(this, la3Var);
        }
        Object obj = b6cVar.v;
        int i3 = b6cVar.x;
        byte b = 1;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            y4c y4cVar = new y4c(lv1Var, kv1Var, ja3Var, b);
            b6cVar.x = 1;
            Object objE = jn4.E(this.a, y4cVar, b6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(String str, i1g i1gVar, la3 la3Var) {
        c6c c6cVar;
        if (la3Var instanceof c6c) {
            c6cVar = (c6c) la3Var;
            int i2 = c6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                c6cVar = new c6c(this, la3Var);
            }
        } else {
            c6cVar = new c6c(this, la3Var);
        }
        Object obj = c6cVar.v;
        int i3 = c6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            a5c a5cVar = new a5c(str, i1gVar, ja3Var, (byte) 4);
            c6cVar.x = 1;
            Object objE = jn4.E(this.a, a5cVar, c6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J(Set set, la3 la3Var) {
        d6c d6cVar;
        if (la3Var instanceof d6c) {
            d6cVar = (d6c) la3Var;
            int i2 = d6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                d6cVar = new d6c(this, la3Var);
            }
        } else {
            d6cVar = new d6c(this, la3Var);
        }
        Object obj = d6cVar.v;
        int i3 = d6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 8);
            d6cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, d6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(Set set, la3 la3Var) {
        e6c e6cVar;
        if (la3Var instanceof e6c) {
            e6cVar = (e6c) la3Var;
            int i2 = e6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                e6cVar = new e6c(this, la3Var);
            }
        } else {
            e6cVar = new e6c(this, la3Var);
        }
        Object obj = e6cVar.v;
        int i3 = e6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 9);
            e6cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, e6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object L(String str, la3 la3Var) {
        f6c f6cVar;
        if (la3Var instanceof f6c) {
            f6cVar = (f6c) la3Var;
            int i2 = f6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                f6cVar = new f6c(this, la3Var);
            }
        } else {
            f6cVar = new f6c(this, la3Var);
        }
        Object obj = f6cVar.v;
        int i3 = f6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 29);
            f6cVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, f6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(Set set, la3 la3Var) {
        g6c g6cVar;
        if (la3Var instanceof g6c) {
            g6cVar = (g6c) la3Var;
            int i2 = g6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                g6cVar = new g6c(this, la3Var);
            }
        } else {
            g6cVar = new g6c(this, la3Var);
        }
        Object obj = g6cVar.v;
        int i3 = g6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 10);
            g6cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, g6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        h6c h6cVar;
        if (la3Var instanceof h6c) {
            h6cVar = (h6c) la3Var;
            int i2 = h6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                h6cVar = new h6c(this, la3Var);
            }
        } else {
            h6cVar = new h6c(this, la3Var);
        }
        Object obj = h6cVar.v;
        int i3 = h6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, (byte) 5);
            h6cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, h6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        i6c i6cVar;
        if (la3Var instanceof i6c) {
            i6cVar = (i6c) la3Var;
            int i2 = i6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                i6cVar = new i6c(this, la3Var);
            }
        } else {
            i6cVar = new i6c(this, la3Var);
        }
        Object obj = i6cVar.v;
        int i3 = i6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, (byte) 6);
            i6cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, i6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P(boolean z2, la3 la3Var) {
        j6c j6cVar;
        if (la3Var instanceof j6c) {
            j6cVar = (j6c) la3Var;
            int i2 = j6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                j6cVar = new j6c(this, la3Var);
            }
        } else {
            j6cVar = new j6c(this, la3Var);
        }
        Object obj = j6cVar.v;
        int i3 = j6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z2, ja3Var, (byte) 19);
            j6cVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, j6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        k6c k6cVar;
        if (la3Var instanceof k6c) {
            k6cVar = (k6c) la3Var;
            int i2 = k6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                k6cVar = new k6c(this, la3Var);
            }
        } else {
            k6cVar = new k6c(this, la3Var);
        }
        Object obj = k6cVar.v;
        int i3 = k6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, (byte) 7);
            k6cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, k6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object R(boolean z2, la3 la3Var) {
        l6c l6cVar;
        if (la3Var instanceof l6c) {
            l6cVar = (l6c) la3Var;
            int i2 = l6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                l6cVar = new l6c(this, la3Var);
            }
        } else {
            l6cVar = new l6c(this, la3Var);
        }
        Object obj = l6cVar.v;
        int i3 = l6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z2, ja3Var, (byte) 20);
            l6cVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, l6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S(String str, i1g i1gVar, la3 la3Var) {
        m6c m6cVar;
        if (la3Var instanceof m6c) {
            m6cVar = (m6c) la3Var;
            int i2 = m6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                m6cVar = new m6c(this, la3Var);
            }
        } else {
            m6cVar = new m6c(this, la3Var);
        }
        Object obj = m6cVar.v;
        int i3 = m6cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            a5c a5cVar = new a5c(str, i1gVar, ja3Var, (byte) 5);
            m6cVar.x = 1;
            Object objE = jn4.E(this.a, a5cVar, m6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object T(String str, String str2, la3 la3Var) {
        p6c p6cVar;
        if (la3Var instanceof p6c) {
            p6cVar = (p6c) la3Var;
            int i2 = p6cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p6cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                p6cVar = new p6c(this, la3Var);
            }
        } else {
            p6cVar = new p6c(this, la3Var);
        }
        Object obj = p6cVar.v;
        int i3 = p6cVar.x;
        if (i3 == 0) {
            d26.N(obj);
            p5c p5cVar = new p5c(str, this, str2, (ja3) null);
            p6cVar.x = 1;
            Object objE = jn4.E(this.a, p5cVar, p6cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(lv1 lv1Var, kv1 kv1Var, la3 la3Var) {
        x4c x4cVar;
        if (la3Var instanceof x4c) {
            x4cVar = (x4c) la3Var;
            int i2 = x4cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x4cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                x4cVar = new x4c(this, la3Var);
            }
        } else {
            x4cVar = new x4c(this, la3Var);
        }
        Object obj = x4cVar.v;
        int i3 = x4cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            y4c y4cVar = new y4c(lv1Var, kv1Var, ja3Var, (byte) 0);
            x4cVar.x = 1;
            Object objE = jn4.E(this.a, y4cVar, x4cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, i1g i1gVar, la3 la3Var) {
        z4c z4cVar;
        if (la3Var instanceof z4c) {
            z4cVar = (z4c) la3Var;
            int i2 = z4cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z4cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                z4cVar = new z4c(this, la3Var);
            }
        } else {
            z4cVar = new z4c(this, la3Var);
        }
        Object obj = z4cVar.v;
        int i3 = z4cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            a5c a5cVar = new a5c(str, i1gVar, ja3Var, (byte) 0);
            z4cVar.x = 1;
            Object objE = jn4.E(this.a, a5cVar, z4cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Set set, la3 la3Var) {
        b5c b5cVar;
        if (la3Var instanceof b5c) {
            b5cVar = (b5c) la3Var;
            int i2 = b5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                b5cVar = new b5c(this, la3Var);
            }
        } else {
            b5cVar = new b5c(this, la3Var);
        }
        Object obj = b5cVar.v;
        int i3 = b5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 2);
            b5cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, b5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(Set set, la3 la3Var) {
        c5c c5cVar;
        if (la3Var instanceof c5c) {
            c5cVar = (c5c) la3Var;
            int i2 = c5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                c5cVar = new c5c(this, la3Var);
            }
        } else {
            c5cVar = new c5c(this, la3Var);
        }
        Object obj = c5cVar.v;
        int i3 = c5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 3);
            c5cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, c5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, la3 la3Var) {
        d5c d5cVar;
        if (la3Var instanceof d5c) {
            d5cVar = (d5c) la3Var;
            int i2 = d5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                d5cVar = new d5c(this, la3Var);
            }
        } else {
            d5cVar = new d5c(this, la3Var);
        }
        Object obj = d5cVar.v;
        int i3 = d5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 25);
            d5cVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, d5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(Set set, la3 la3Var) {
        e5c e5cVar;
        if (la3Var instanceof e5c) {
            e5cVar = (e5c) la3Var;
            int i2 = e5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                e5cVar = new e5c(this, la3Var);
            }
        } else {
            e5cVar = new e5c(this, la3Var);
        }
        Object obj = e5cVar.v;
        int i3 = e5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 4);
            e5cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, e5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        f5c f5cVar;
        if (la3Var instanceof f5c) {
            f5cVar = (f5c) la3Var;
            int i2 = f5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                f5cVar = new f5c(this, la3Var);
            }
        } else {
            f5cVar = new f5c(this, la3Var);
        }
        Object obj = f5cVar.v;
        int i3 = f5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, (byte) 0);
            f5cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, f5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        h5c h5cVar;
        if (la3Var instanceof h5c) {
            h5cVar = (h5c) la3Var;
            int i2 = h5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                h5cVar = new h5c(this, la3Var);
            }
        } else {
            h5cVar = new h5c(this, la3Var);
        }
        Object obj = h5cVar.v;
        int i3 = h5cVar.x;
        byte b = 1;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, b);
            h5cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, h5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(boolean z2, la3 la3Var) {
        i5c i5cVar;
        if (la3Var instanceof i5c) {
            i5cVar = (i5c) la3Var;
            int i2 = i5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                i5cVar = new i5c(this, la3Var);
            }
        } else {
            i5cVar = new i5c(this, la3Var);
        }
        Object obj = i5cVar.v;
        int i3 = i5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z2, ja3Var, (byte) 16);
            i5cVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, i5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(m9c m9cVar, i1g i1gVar, la3 la3Var) {
        j5c j5cVar;
        if (la3Var instanceof j5c) {
            j5cVar = (j5c) la3Var;
            int i2 = j5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                j5cVar = new j5c(this, la3Var);
            }
        } else {
            j5cVar = new j5c(this, la3Var);
        }
        Object obj = j5cVar.v;
        int i3 = j5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            g5c g5cVar = new g5c(m9cVar, i1gVar, ja3Var, (byte) 2);
            j5cVar.x = 1;
            Object objE = jn4.E(this.a, g5cVar, j5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(Set set, la3 la3Var) {
        k5c k5cVar;
        if (la3Var instanceof k5c) {
            k5cVar = (k5c) la3Var;
            int i2 = k5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                k5cVar = new k5c(this, la3Var);
            }
        } else {
            k5cVar = new k5c(this, la3Var);
        }
        Object obj = k5cVar.v;
        int i3 = k5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 5);
            k5cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, k5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(boolean z2, la3 la3Var) {
        l5c l5cVar;
        if (la3Var instanceof l5c) {
            l5cVar = (l5c) la3Var;
            int i2 = l5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                l5cVar = new l5c(this, la3Var);
            }
        } else {
            l5cVar = new l5c(this, la3Var);
        }
        Object obj = l5cVar.v;
        int i3 = l5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z2, ja3Var, (byte) 17);
            l5cVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, l5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(String str, ja3 ja3Var) {
        m5c m5cVar;
        if (ja3Var instanceof m5c) {
            m5cVar = (m5c) ja3Var;
            int i2 = m5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                m5cVar = new m5c(this, ja3Var);
            }
        } else {
            m5cVar = new m5c(this, ja3Var);
        }
        Object obj = m5cVar.v;
        int i3 = m5cVar.x;
        ja3 ja3Var2 = null;
        if (i3 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var2, (byte) 26);
            m5cVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, m5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(String str, la3 la3Var) {
        n5c n5cVar;
        if (la3Var instanceof n5c) {
            n5cVar = (n5c) la3Var;
            int i2 = n5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                n5cVar = new n5c(this, la3Var);
            }
        } else {
            n5cVar = new n5c(this, la3Var);
        }
        Object obj = n5cVar.v;
        int i3 = n5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 27);
            n5cVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, n5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(String str, String str2, la3 la3Var) {
        o5c o5cVar;
        if (la3Var instanceof o5c) {
            o5cVar = (o5c) la3Var;
            int i2 = o5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                o5cVar = new o5c(this, la3Var);
            }
        } else {
            o5cVar = new o5c(this, la3Var);
        }
        Object obj = o5cVar.v;
        int i3 = o5cVar.x;
        if (i3 == 0) {
            d26.N(obj);
            p5c p5cVar = new p5c(this, str, str2, (ja3) null);
            o5cVar.x = 1;
            Object objE = jn4.E(this.a, p5cVar, o5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(String str, i1g i1gVar, la3 la3Var) {
        q5c q5cVar;
        if (la3Var instanceof q5c) {
            q5cVar = (q5c) la3Var;
            int i2 = q5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                q5cVar = new q5c(this, la3Var);
            }
        } else {
            q5cVar = new q5c(this, la3Var);
        }
        Object obj = q5cVar.v;
        int i3 = q5cVar.x;
        byte b = 1;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            a5c a5cVar = new a5c(str, i1gVar, ja3Var, b);
            q5cVar.x = 1;
            Object objE = jn4.E(this.a, a5cVar, q5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(lv1 lv1Var, la3 la3Var) {
        r5c r5cVar;
        if (la3Var instanceof r5c) {
            r5cVar = (r5c) la3Var;
            int i2 = r5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                r5cVar = new r5c(this, la3Var);
            }
        } else {
            r5cVar = new r5c(this, la3Var);
        }
        Object obj = r5cVar.v;
        int i3 = r5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(lv1Var, ja3Var, (byte) 8);
            r5cVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, r5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(String str, i1g i1gVar, la3 la3Var) {
        s5c s5cVar;
        if (la3Var instanceof s5c) {
            s5cVar = (s5c) la3Var;
            int i2 = s5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                s5cVar = new s5c(this, la3Var);
            }
        } else {
            s5cVar = new s5c(this, la3Var);
        }
        Object obj = s5cVar.v;
        int i3 = s5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            a5c a5cVar = new a5c(str, i1gVar, ja3Var, (byte) 2);
            s5cVar.x = 1;
            Object objE = jn4.E(this.a, a5cVar, s5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(Set set, la3 la3Var) {
        t5c t5cVar;
        if (la3Var instanceof t5c) {
            t5cVar = (t5c) la3Var;
            int i2 = t5cVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t5cVar.x = i2 - Integer.MIN_VALUE;
            } else {
                t5cVar = new t5c(this, la3Var);
            }
        } else {
            t5cVar = new t5c(this, la3Var);
        }
        Object obj = t5cVar.v;
        int i3 = t5cVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ox5 ox5Var = new ox5(set, ja3Var, (byte) 6);
            t5cVar.x = 1;
            Object objE = jn4.E(this.a, ox5Var, t5cVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
