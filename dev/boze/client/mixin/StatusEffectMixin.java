package dev.boze.client.mixin;

import dev.boze.client.nT;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEffect.class)
public abstract class StatusEffectMixin {
   @Shadow
   @Final
   @Mutable
   private Function particleFactory;
   private static final long a = 122690237029313L;
   private static final Map d = new HashMap(13);

   @Shadow
   public abstract int getColor();

   @Inject(method = "<init>(Lnet/minecraft/world/effect/MobEffectCategory;I)V", at = @At("TAIL"))
   private void onInit(MobEffectCategory var1, int var2, CallbackInfo var3) {
      this.particleFactory = var1x -> {
         long var2x = a ^ 138114371035790L;

         int var10000;
         label17: {
            try {
               if (var1x.isAmbient()) {
                  var10000 = 32;
                  break label17;
               }
            } catch (MatchException var5) {
               long var10001 = -244967210878928216L;
               throw a(var5);
            }

            var10000 = 255;
         }

         int var4 = var10000;
         return ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, ARGB.color(var4, this.getColor()));
      };
   }

   @Inject(method = "getColor", at = @At("HEAD"), cancellable = true)
   private void getColor$HEAD(CallbackInfoReturnable var1) {
      long var2 = a ^ 38048634003642L;

      try {
         nT var10000 = nT.x;
         Object[] var14 = new Object[0];
         long var10002 = -4763497609006246791L;
         if (!var10000.m(var14)) {
            return;
         }
      } catch (MatchException var12) {
         long var10001 = -4706845892640556900L;
         throw a(var12);
      }

      Identifier var4 = BuiltInRegistries.MOB_EFFECT.getKey((MobEffect)this);

      try {
         if (var4 == null) {
            return;
         }
      } catch (MatchException var11) {
         long var15 = -4706845892640556900L;
         throw a(var11);
      }

      String var6 = var4.getPath();
      int var7 = -1;

      label371: {
         label370: {
            label369: {
               label368: {
                  label367: {
                     label366: {
                        label365: {
                           label364: {
                              label363: {
                                 label362: {
                                    label361: {
                                       label360: {
                                          label359: {
                                             label358: {
                                                label357: {
                                                   label356: {
                                                      label355: {
                                                         label354: {
                                                            label353: {
                                                               label352: {
                                                                  label351: {
                                                                     label350: {
                                                                        label349: {
                                                                           label348: {
                                                                              label347: {
                                                                                 label346: {
                                                                                    label345: {
                                                                                       label344: {
                                                                                          label343: {
                                                                                             label342: {
                                                                                                label341: {
                                                                                                   label340: {
                                                                                                      label339: {
                                                                                                         try {
                                                                                                            switch (var6.hashCode()) {
                                                                                                               case -1781004809:
                                                                                                                  break;
                                                                                                               case -1259714865:
                                                                                                                  break label360;
                                                                                                               case -1248513139:
                                                                                                                  break label345;
                                                                                                               case -1206104397:
                                                                                                                  break label358;
                                                                                                               case -1130648966:
                                                                                                                  break label344;
                                                                                                               case -1083012136:
                                                                                                                  break label342;
                                                                                                               case -1052579859:
                                                                                                                  break label355;
                                                                                                               case -982749432:
                                                                                                                  break label346;
                                                                                                               case -840436278:
                                                                                                                  break label364;
                                                                                                               case -787569677:
                                                                                                                  break label351;
                                                                                                               case -736186929:
                                                                                                                  break label349;
                                                                                                               case -606546085:
                                                                                                                  break label368;
                                                                                                               case -306977811:
                                                                                                                  break label363;
                                                                                                               case -251715502:
                                                                                                                  break label339;
                                                                                                               case -230491182:
                                                                                                                  break label361;
                                                                                                               case -115925116:
                                                                                                                  break label365;
                                                                                                               case -84082086:
                                                                                                                  break label343;
                                                                                                               case 3333041:
                                                                                                                  break label350;
                                                                                                               case 99050123:
                                                                                                                  break label353;
                                                                                                               case 109641799:
                                                                                                                  break label341;
                                                                                                               case 121707317:
                                                                                                                  break label362;
                                                                                                               case 151619372:
                                                                                                                  break label357;
                                                                                                               case 612700494:
                                                                                                                  break label366;
                                                                                                               case 845042688:
                                                                                                                  break label359;
                                                                                                               case 1032770443:
                                                                                                                  break label347;
                                                                                                               case 1254846936:
                                                                                                                  break label354;
                                                                                                               case 1623775714:
                                                                                                                  break label340;
                                                                                                               case 1741803213:
                                                                                                                  break label369;
                                                                                                               case 1749920239:
                                                                                                                  if (!var6.equals("night_vision")) {
                                                                                                                     break label371;
                                                                                                                  }
                                                                                                                  break label370;
                                                                                                               case 1759922761:
                                                                                                                  break label352;
                                                                                                               case 1791316033:
                                                                                                                  break label348;
                                                                                                               case 1863800889:
                                                                                                                  break label356;
                                                                                                               case 2139296513:
                                                                                                                  break label367;
                                                                                                               default:
                                                                                                                  break label371;
                                                                                                            }
                                                                                                         } catch (MatchException var10) {
                                                                                                            long var16 = -4706845892640556900L;
                                                                                                            throw a(var10);
                                                                                                         }

                                                                                                         if (var6.equals("invisibility")) {
                                                                                                            var7 = 1;
                                                                                                         }
                                                                                                         break label371;
                                                                                                      }

                                                                                                      if (var6.equals("jump_boost")) {
                                                                                                         var7 = 2;
                                                                                                      }
                                                                                                      break label371;
                                                                                                   }

                                                                                                   if (var6.equals("fire_resistance")) {
                                                                                                      var7 = 3;
                                                                                                   }
                                                                                                   break label371;
                                                                                                }

                                                                                                if (var6.equals("speed")) {
                                                                                                   var7 = 4;
                                                                                                }
                                                                                                break label371;
                                                                                             }

                                                                                             if (var6.equals("slowness")) {
                                                                                                var7 = 5;
                                                                                             }
                                                                                             break label371;
                                                                                          }

                                                                                          if (var6.equals("water_breathing")) {
                                                                                             var7 = 6;
                                                                                          }
                                                                                          break label371;
                                                                                       }

                                                                                       if (var6.equals("instant_health")) {
                                                                                          var7 = 7;
                                                                                       }
                                                                                       break label371;
                                                                                    }

                                                                                    if (var6.equals("instant_damage")) {
                                                                                       var7 = 8;
                                                                                    }
                                                                                    break label371;
                                                                                 }

                                                                                 if (var6.equals("poison")) {
                                                                                    var7 = 9;
                                                                                 }
                                                                                 break label371;
                                                                              }

                                                                              if (var6.equals("regeneration")) {
                                                                                 var7 = 10;
                                                                              }
                                                                              break label371;
                                                                           }

                                                                           if (var6.equals("strength")) {
                                                                              var7 = 11;
                                                                           }
                                                                           break label371;
                                                                        }

                                                                        if (var6.equals("weakness")) {
                                                                           var7 = 12;
                                                                        }
                                                                        break label371;
                                                                     }

                                                                     if (var6.equals("luck")) {
                                                                        var7 = 13;
                                                                     }
                                                                     break label371;
                                                                  }

                                                                  if (var6.equals("wither")) {
                                                                     var7 = 14;
                                                                  }
                                                                  break label371;
                                                               }

                                                               if (var6.equals("slow_falling")) {
                                                                  var7 = 15;
                                                               }
                                                               break label371;
                                                            }

                                                            if (var6.equals("haste")) {
                                                               var7 = 16;
                                                            }
                                                            break label371;
                                                         }

                                                         if (var6.equals("mining_fatigue")) {
                                                            var7 = 17;
                                                         }
                                                         break label371;
                                                      }

                                                      if (var6.equals("nausea")) {
                                                         var7 = 18;
                                                      }
                                                      break label371;
                                                   }

                                                   if (var6.equals("resistance")) {
                                                      var7 = 19;
                                                   }
                                                   break label371;
                                                }

                                                if (var6.equals("blindness")) {
                                                   var7 = 20;
                                                }
                                                break label371;
                                             }

                                             if (var6.equals("hunger")) {
                                                var7 = 21;
                                             }
                                             break label371;
                                          }

                                          if (var6.equals("health_boost")) {
                                             var7 = 22;
                                          }
                                          break label371;
                                       }

                                       if (var6.equals("absorption")) {
                                          var7 = 23;
                                       }
                                       break label371;
                                    }

                                    if (var6.equals("saturation")) {
                                       var7 = 24;
                                    }
                                    break label371;
                                 }

                                 if (var6.equals("glowing")) {
                                    var7 = 25;
                                 }
                                 break label371;
                              }

                              if (var6.equals("levitation")) {
                                 var7 = 26;
                              }
                              break label371;
                           }

                           if (var6.equals("unluck")) {
                              var7 = 27;
                           }
                           break label371;
                        }

                        if (var6.equals("conduit_power")) {
                           var7 = 28;
                        }
                        break label371;
                     }

                     if (var6.equals("dolphins_grace")) {
                        var7 = 29;
                     }
                     break label371;
                  }

                  if (var6.equals("bad_omen")) {
                     var7 = 30;
                  }
                  break label371;
               }

               if (var6.equals("hero_of_the_village")) {
                  var7 = 31;
               }
               break label371;
            }

            if (var6.equals("darkness")) {
               var7 = 32;
            }
            break label371;
         }

         var7 = 0;
      }

      int var13;
      label267: {
         label266: {
            label265: {
               label264: {
                  label263: {
                     label262: {
                        label261: {
                           label260: {
                              label259: {
                                 label258: {
                                    label257: {
                                       label256: {
                                          label255: {
                                             label254: {
                                                label253: {
                                                   label252: {
                                                      label251: {
                                                         label250: {
                                                            label249: {
                                                               label248: {
                                                                  label247: {
                                                                     label246: {
                                                                        label245: {
                                                                           label244: {
                                                                              label243: {
                                                                                 label242: {
                                                                                    label241: {
                                                                                       label240: {
                                                                                          label239: {
                                                                                             label238: {
                                                                                                label237: {
                                                                                                   label236: {
                                                                                                      label235: {
                                                                                                         try {
                                                                                                            switch (var7) {
                                                                                                               case 0:
                                                                                                                  var13 = 2039713;
                                                                                                                  break label267;
                                                                                                               case 1:
                                                                                                                  break label266;
                                                                                                               case 2:
                                                                                                                  break label265;
                                                                                                               case 3:
                                                                                                                  break label264;
                                                                                                               case 4:
                                                                                                                  break label263;
                                                                                                               case 5:
                                                                                                                  break label262;
                                                                                                               case 6:
                                                                                                                  break label261;
                                                                                                               case 7:
                                                                                                                  break label260;
                                                                                                               case 8:
                                                                                                                  break label259;
                                                                                                               case 9:
                                                                                                                  break label258;
                                                                                                               case 10:
                                                                                                                  break label257;
                                                                                                               case 11:
                                                                                                                  break label256;
                                                                                                               case 12:
                                                                                                                  break label255;
                                                                                                               case 13:
                                                                                                                  break label254;
                                                                                                               case 14:
                                                                                                                  break label253;
                                                                                                               case 15:
                                                                                                                  break label252;
                                                                                                               case 16:
                                                                                                                  break label251;
                                                                                                               case 17:
                                                                                                                  break label250;
                                                                                                               case 18:
                                                                                                                  break label249;
                                                                                                               case 19:
                                                                                                                  break label248;
                                                                                                               case 20:
                                                                                                                  break label247;
                                                                                                               case 21:
                                                                                                                  break label246;
                                                                                                               case 22:
                                                                                                                  break label245;
                                                                                                               case 23:
                                                                                                                  break label244;
                                                                                                               case 24:
                                                                                                                  break label243;
                                                                                                               case 25:
                                                                                                                  break label242;
                                                                                                               case 26:
                                                                                                                  break label241;
                                                                                                               case 27:
                                                                                                                  break label240;
                                                                                                               case 28:
                                                                                                                  break label239;
                                                                                                               case 29:
                                                                                                                  break label238;
                                                                                                               case 30:
                                                                                                                  break label237;
                                                                                                               case 31:
                                                                                                                  break label236;
                                                                                                               case 32:
                                                                                                                  break label235;
                                                                                                            }
                                                                                                         } catch (MatchException var9) {
                                                                                                            long var17 = -4706845892640556900L;
                                                                                                            throw a(var9);
                                                                                                         }

                                                                                                         var13 = -1;
                                                                                                         break label267;
                                                                                                      }

                                                                                                      var13 = 2696993;
                                                                                                      break label267;
                                                                                                   }

                                                                                                   var13 = 4521796;
                                                                                                   break label267;
                                                                                                }

                                                                                                var13 = 745784;
                                                                                                break label267;
                                                                                             }

                                                                                             var13 = 8954814;
                                                                                             break label267;
                                                                                          }

                                                                                          var13 = 1950417;
                                                                                          break label267;
                                                                                       }

                                                                                       var13 = 12624973;
                                                                                       break label267;
                                                                                    }

                                                                                    var13 = 13565951;
                                                                                    break label267;
                                                                                 }

                                                                                 var13 = 9740385;
                                                                                 break label267;
                                                                              }

                                                                              var13 = 16262179;
                                                                              break label267;
                                                                           }

                                                                           var13 = 2445989;
                                                                           break label267;
                                                                        }

                                                                        var13 = 16284963;
                                                                        break label267;
                                                                     }

                                                                     var13 = 5797459;
                                                                     break label267;
                                                                  }

                                                                  var13 = 2039587;
                                                                  break label267;
                                                               }

                                                               var13 = 10044730;
                                                               break label267;
                                                            }

                                                            var13 = 5578058;
                                                            break label267;
                                                         }

                                                         var13 = 4866583;
                                                         break label267;
                                                      }

                                                      var13 = 14270531;
                                                      break label267;
                                                   }

                                                   var13 = 13565951;
                                                   break label267;
                                                }

                                                var13 = 3484199;
                                                break label267;
                                             }

                                             var13 = 3381504;
                                             break label267;
                                          }

                                          var13 = 4738376;
                                          break label267;
                                       }

                                       var13 = 9643043;
                                       break label267;
                                    }

                                    var13 = 13458603;
                                    break label267;
                                 }

                                 var13 = 5149489;
                                 break label267;
                              }

                              var13 = 4393481;
                              break label267;
                           }

                           var13 = 16262179;
                           break label267;
                        }

                        var13 = 3035801;
                        break label267;
                     }

                     var13 = 5926017;
                     break label267;
                  }

                  var13 = 8171462;
                  break label267;
               }

               var13 = 14981690;
               break label267;
            }

            var13 = 7889559;
            break label267;
         }

         var13 = 8356754;
      }

      int var5 = var13;

      try {
         if (var5 != -1) {
            var1.setReturnValue(var5);
         }
      } catch (MatchException var8) {
         long var18 = -4706845892640556900L;
         throw a(var8);
      }
   }
}
