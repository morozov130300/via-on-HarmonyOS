package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public abstract class a24 {
    public static final y14 A0;
    public static final y14 B0;
    public static final y14 C0;
    public static final y14 D0;
    public static final y14 E0;
    public static final y14 F0;
    public static final y14 G0;
    public static final y14 H0;
    public static final y14 I0;
    public static final y14 J0;
    public static final y14 K0;
    public static final y14 M;
    public static final y14 N;
    public static final y14 O;
    public static final y14 P;
    public static final y14 Q;
    public static final y14 R;
    public static final y14 S;
    public static final y14 T;
    public static final y14 U;
    public static final y14 V;
    public static final y14 W;
    public static final y14 X;
    public static final y14 Y;
    public static final y14 Z;
    public static final y14 a0;
    public static final y14 b0;
    public static final y14 c0;
    public static final y14 d0;
    public static final y14 e0;
    public static final y14 f0;
    public static final y14 g0;
    public static final y14 h0;
    public static final y14 i0;
    public static final y14 j0;
    public static final y14 k0;
    public static final y14 l0;
    public static final y14 m0;
    public static final y14 n0;
    public static final y14 o0;
    public static final y14 p0;
    public static final y14 q0;
    public static final y14 r0;
    public static final y14 s0;
    public static final y14 t0;
    public static final y14 u0;
    public static final y14 v0;
    public static final y14 w0;
    public static final y14 x0;
    public static final y14 y0;
    public static final y14 z0;
    public static final List a = Collections.synchronizedList(new ArrayList());
    public static final Set b = Collections.synchronizedSet(new HashSet());
    public static final y14 c = a("measurement.ad_id_cache_time", 10000L, 10000L, new s14() { // from class: sv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.o());
        }
    });
    public static final y14 d = a("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, 3600000L, new s14() { // from class: ou3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.p());
        }
    });
    public static final y14 e = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new s14() { // from class: aw3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.A());
        }
    });
    public static final y14 f = a("measurement.config.cache_time", 86400000L, 3600000L, new s14() { // from class: yw3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.r());
        }
    });
    public static final y14 g = a("measurement.config.url_scheme", "https", "https", new s14() { // from class: hy3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return hi4.m();
        }
    });
    public static final y14 h = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new s14() { // from class: az3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return hi4.l();
        }
    });
    public static final y14 i = a("measurement.upload.max_bundles", 100, 100, new s14() { // from class: f04
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.L());
        }
    });
    public static final y14 j = a("measurement.upload.max_batch_size", 65536, 65536, new s14() { // from class: v04
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.g());
        }
    });
    public static final y14 k = a("measurement.upload.max_bundle_size", 65536, 65536, new s14() { // from class: d14
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.K());
        }
    });
    public static final y14 l = a("measurement.upload.max_events_per_bundle", 1000, 1000, new s14() { // from class: f14
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.b());
        }
    });
    public static final y14 m = a("measurement.upload.max_events_per_day", 100000, 100000, new s14() { // from class: nw3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.c());
        }
    });
    public static final y14 n = a("measurement.upload.max_error_events_per_day", 1000, 1000, new s14() { // from class: vx3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.a());
        }
    });
    public static final y14 o = a("measurement.upload.max_public_events_per_day", 50000, 50000, new s14() { // from class: qy3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.d());
        }
    });
    public static final y14 p = a("measurement.upload.max_conversions_per_day", 10000, 10000, new s14() { // from class: gz3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.M());
        }
    });
    public static final y14 q = a("measurement.upload.max_realtime_events_per_day", 10, 10, new s14() { // from class: k04
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.f());
        }
    });
    public static final y14 r = a("measurement.store.max_stored_events_per_app", 100000, 100000, new s14() { // from class: y04
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.u());
        }
    });
    public static final y14 s = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new s14() { // from class: o14
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return hi4.n();
        }
    });
    public static final y14 t = a("measurement.upload.backoff_period", 43200000L, 43200000L, new s14() { // from class: q14
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.H());
        }
    });
    public static final y14 u = a("measurement.upload.window_interval", 3600000L, 3600000L, new s14() { // from class: ku3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.j());
        }
    });
    public static final y14 v = a("measurement.upload.interval", 3600000L, 3600000L, new s14() { // from class: mu3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.J());
        }
    });
    public static final y14 w = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new s14() { // from class: ev3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.B());
        }
    });
    public static final y14 x = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new s14() { // from class: gv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.s());
        }
    });
    public static final y14 y = a("measurement.upload.minimum_delay", 500L, 500L, new s14() { // from class: iv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.z());
        }
    });
    public static final y14 z = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new s14() { // from class: kv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.y());
        }
    });
    public static final y14 A = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new s14() { // from class: mv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.E());
        }
    });
    public static final y14 B = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new s14() { // from class: ov3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.C());
        }
    });
    public static final y14 C = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new s14() { // from class: qv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.I());
        }
    });
    public static final y14 D = a("measurement.upload.retry_time", 1800000L, 1800000L, new s14() { // from class: uv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.i());
        }
    });
    public static final y14 E = a("measurement.upload.retry_count", 6, 6, new s14() { // from class: wv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.h());
        }
    });
    public static final y14 F = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new s14() { // from class: yv3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.e());
        }
    });
    public static final y14 G = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new s14() { // from class: bw3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.t());
        }
    });
    public static final y14 H = a("measurement.audience.filter_result_max_count", 200, 200, new s14() { // from class: dw3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Integer.valueOf((int) hi4.w());
        }
    });
    public static final y14 I = a("measurement.upload.max_public_user_properties", 25, 25, null);
    public static final y14 J = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
    public static final y14 K = a("measurement.upload.max_public_event_params", 25, 25, null);
    public static final y14 L = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new s14() { // from class: fw3
        @Override // defpackage.s14
        public final Object zza() {
            List list = a24.a;
            return Long.valueOf(hi4.D());
        }
    });

    static {
        Boolean bool = Boolean.FALSE;
        M = a("measurement.test.boolean_flag", bool, bool, new s14() { // from class: hw3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(kk4.f());
            }
        });
        N = a("measurement.test.string_flag", "---", "---", new s14() { // from class: jw3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return kk4.e();
            }
        });
        O = a("measurement.test.long_flag", -1L, -1L, new s14() { // from class: lw3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Long.valueOf(kk4.c());
            }
        });
        P = a("measurement.test.int_flag", -2, -2, new s14() { // from class: qw3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Integer.valueOf((int) kk4.b());
            }
        });
        Double dValueOf = Double.valueOf(-3.0d);
        Q = a("measurement.test.double_flag", dValueOf, dValueOf, new s14() { // from class: sw3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Double.valueOf(kk4.a());
            }
        });
        R = a("measurement.experiment.max_ids", 50, 50, new s14() { // from class: uw3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Integer.valueOf((int) hi4.v());
            }
        });
        S = a("measurement.upload.max_item_scoped_custom_parameters", 27, 27, new s14() { // from class: ww3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Integer.valueOf((int) hi4.x());
            }
        });
        T = a("measurement.max_bundles_per_iteration", 100, 100, new s14() { // from class: ax3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Integer.valueOf((int) hi4.q());
            }
        });
        U = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new s14() { // from class: cx3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Long.valueOf(hi4.F());
            }
        });
        V = a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new s14() { // from class: px3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Long.valueOf(hi4.G());
            }
        });
        Boolean bool2 = Boolean.TRUE;
        W = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new s14() { // from class: rx3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(nk4.b());
            }
        });
        X = a("measurement.quality.checksum", bool, bool, null);
        Y = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new s14() { // from class: tx3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(wi4.d());
            }
        });
        Z = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new s14() { // from class: xx3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(wi4.c());
            }
        });
        a0 = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new s14() { // from class: zx3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(wi4.e());
            }
        });
        b0 = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new s14() { // from class: by3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(am4.b());
            }
        });
        c0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new s14() { // from class: dy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(xj4.b());
            }
        });
        d0 = a("measurement.lifecycle.app_in_background_parameter", bool, bool, new s14() { // from class: fy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ak4.b());
            }
        });
        e0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new s14() { // from class: jy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(xl4.c());
            }
        });
        f0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new s14() { // from class: ly3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(dm4.b());
            }
        });
        g0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new s14() { // from class: my3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(qi4.c());
            }
        });
        h0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new s14() { // from class: oy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(lj4.c());
            }
        });
        i0 = a("measurement.collection.synthetic_data_mitigation", bool, bool, new s14() { // from class: sy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ul4.b());
            }
        });
        j0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new s14() { // from class: uy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Integer.valueOf((int) ki4.a());
            }
        });
        k0 = a("measurement.client.click_identifier_control.dev", bool, bool, new s14() { // from class: vy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(bi4.b());
            }
        });
        l0 = a("measurement.service.click_identifier_control", bool, bool, new s14() { // from class: xy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ei4.b());
            }
        });
        m0 = a("measurement.service.store_null_safelist", bool2, bool2, new s14() { // from class: yy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ni4.c());
            }
        });
        n0 = a("measurement.service.store_safelist", bool2, bool2, new s14() { // from class: zy3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ni4.d());
            }
        });
        o0 = a("measurement.collection.enable_session_stitching_token.first_open_fix", bool2, bool2, new s14() { // from class: bz3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(cl4.d());
            }
        });
        p0 = a("measurement.collection.enable_session_stitching_token.client.dev", bool2, bool2, new s14() { // from class: cz3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(cl4.c());
            }
        });
        q0 = a("measurement.session_stitching_token_enabled", bool, bool, new s14() { // from class: ez3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(cl4.e());
            }
        });
        r0 = a("measurement.sgtm.client.dev", bool, bool, new s14() { // from class: rz3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(rl4.c());
            }
        });
        s0 = a("measurement.sgtm.service", bool, bool, new s14() { // from class: tz3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(rl4.d());
            }
        });
        t0 = a("measurement.redaction.retain_major_os_version", bool2, bool2, new s14() { // from class: vz3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(tk4.b());
            }
        });
        u0 = a("measurement.redaction.scion_payload_generator", bool2, bool2, new s14() { // from class: xz3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(tk4.c());
            }
        });
        v0 = a("measurement.service.clear_global_params_on_uninstall", bool2, bool2, new s14() { // from class: zz3
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(oj4.c());
            }
        });
        w0 = a("measurement.sessionid.enable_client_session_id", bool2, bool2, new s14() { // from class: b04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(zk4.c());
            }
        });
        x0 = a("measurement.sfmc.client", bool2, bool2, new s14() { // from class: d04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ol4.c());
            }
        });
        y0 = a("measurement.sfmc.service", bool2, bool2, new s14() { // from class: g04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ol4.d());
            }
        });
        z0 = a("measurement.gmscore_feature_tracking", bool2, bool2, new s14() { // from class: i04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(rj4.c());
            }
        });
        A0 = a("measurement.fix_health_monitor_stack_trace", bool2, bool2, new s14() { // from class: l04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(ij4.c());
            }
        });
        B0 = a("measurement.item_scoped_custom_parameters.client", bool2, bool2, new s14() { // from class: m04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(uj4.c());
            }
        });
        C0 = a("measurement.item_scoped_custom_parameters.service", bool, bool, new s14() { // from class: n04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(uj4.d());
            }
        });
        D0 = a("measurement.remove_app_background.client", bool, bool, new s14() { // from class: o04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(wk4.c());
            }
        });
        E0 = a("measurement.rb.attribution.service", bool, bool, new s14() { // from class: p04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(qk4.b());
            }
        });
        F0 = a("measurement.collection.client.log_target_api_version", bool2, bool2, new s14() { // from class: q04
            @Override // defpackage.s14
            public final Object zza() {
                return Boolean.valueOf(dk4.c());
            }
        });
        G0 = a("measurement.collection.service.log_target_api_version", bool2, bool2, new s14() { // from class: s04
            @Override // defpackage.s14
            public final Object zza() {
                return Boolean.valueOf(dk4.d());
            }
        });
        H0 = a("measurement.client.deep_link_referrer_fix", bool2, bool2, new s14() { // from class: t04
            @Override // defpackage.s14
            public final Object zza() {
                return Boolean.valueOf(fj4.c());
            }
        });
        I0 = a("measurement.client.sessions.enable_fix_background_engagement", bool, bool, new s14() { // from class: w04
            @Override // defpackage.s14
            public final Object zza() {
                return Boolean.valueOf(fl4.b());
            }
        });
        J0 = a("measurement.link_sst_to_sid", bool2, bool2, new s14() { // from class: z04
            @Override // defpackage.s14
            public final Object zza() {
                List list = a24.a;
                return Boolean.valueOf(cl4.f());
            }
        });
        K0 = a("measurement.client.ad_id_consent_fix", bool2, bool2, new s14() { // from class: b14
            @Override // defpackage.s14
            public final Object zza() {
                return Boolean.valueOf(ti4.c());
            }
        });
    }

    public static y14 a(String str, Object obj, Object obj2, s14 s14Var) {
        y14 y14Var = new y14(str, obj, obj2, s14Var, null);
        a.add(y14Var);
        return y14Var;
    }
}
